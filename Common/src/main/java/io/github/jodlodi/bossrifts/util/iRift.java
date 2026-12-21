package io.github.jodlodi.bossrifts.util;

import io.github.jodlodi.bossrifts.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@NullMarked
public interface iRift<T> {
	int USE_DURATION = 300;
	int TRANSITION_TIME = 50;
	int SHUFFLE_OFFSET = 5;
	int COMPRESS_OFFSET = 10;

	long getSeed(T t);

	Optional<BlockPos> savedPos(T t);

	Optional<ResourceKey<Level>> savedWorld(T t);

	default void sendToSpawn(T t, MinecraftServer server, Entity entity, @Nullable UUID serverPlayer) {
		this.sendToSpawn(t, server, entity, serverPlayer == null ? null : server.getPlayerList().getPlayer(serverPlayer));
	}

	default void sendToSpawn(T t, MinecraftServer server, Entity entity, @Nullable ServerPlayer serverPlayer) {
		Optional<ServerPlayer.RespawnConfig> config = Optional.ofNullable(serverPlayer != null ? serverPlayer.getRespawnConfig() : null);
		ResourceKey<Level> key = this.savedWorld(t).or(() -> config.map(respawnConfig -> respawnConfig.respawnData().dimension())).orElse(Level.OVERWORLD);

		ServerLevel spawnWorld = server.getLevel(key);
		if (spawnWorld == null) spawnWorld = Objects.requireNonNull(server.getLevel(Level.OVERWORLD));

		Vec3 vector3d = this.getSpawnPos(t, spawnWorld, config.orElse(null));
		Vec3 mod = Services.EVENT.onTeleport(entity, spawnWorld, vector3d);
		if (mod == null) return;

		if (entity instanceof ServerPlayer player) {
			ChunkPos chunkpos = ChunkPos.containing(BlockPos.containing(mod));
			spawnWorld.getChunkSource().addTicketWithRadius(TicketType.PORTAL, chunkpos, 1);
			entity.stopRiding();

			if (player.isSleeping()) player.stopSleepInBed(true, true);
			if (spawnWorld == entity.level()) {
				player.connection.teleport(mod.x, mod.y, mod.z, entity.getYRot(), entity.getXRot());
			} else {
				player.teleportTo(spawnWorld, mod.x, mod.y, mod.z, Set.of(), entity.getYRot(), entity.getXRot(), true);
			}
		} else {
			float f1 = Mth.wrapDegrees(entity.getYRot());
			float f = Mth.wrapDegrees(entity.getXRot());

			f = Math.clamp(f, -90.0F, 90.0F);
			if (spawnWorld == entity.level()) {
				entity.moveOrInterpolateTo(mod, f1, f);
				entity.setYHeadRot(f1);
			} else {
				entity.unRide();
				Entity newEntity = entity.getType().create(spawnWorld, EntitySpawnReason.TRIGGERED);
				if (newEntity != null) {
					newEntity.restoreFrom(entity);
					entity.remove(Entity.RemovalReason.DISCARDED);
					newEntity.moveOrInterpolateTo(mod, f1, f);
					newEntity.setYHeadRot(f1);
					spawnWorld.addFreshEntity(newEntity);
				}
			}
		}
		if (!(entity instanceof LivingEntity living) || !living.isFallFlying()) {
			entity.setDeltaMovement(entity.getDeltaMovement().multiply(1.0D, 0.0D, 1.0D));
			entity.setOnGround(true);
		}
		if (entity instanceof Mob mob) mob.getNavigation().stop();
		if (entity instanceof ItemEntity item) item.setExtendedLifetime();
	}

	default Vec3 getSpawnPos(T t, ServerLevel spawnWorld, @Nullable ServerPlayer.RespawnConfig config) {
		BlockPos spawnPoint = this.savedPos(t).orElse(null);
		if (spawnPoint != null) {
			return new Vec3(spawnPoint.getX() + 0.5D, spawnPoint.getY() + 1.0D, spawnPoint.getZ() + 0.5D);
		}

		if (config != null) {
			Optional<ServerPlayer.RespawnPosAngle> result = ServerPlayer.findRespawnAndUseSpawnBlock(spawnWorld, config, true);
			if (result.isPresent()) return result.get().position();
		}

		BlockPos shared = spawnWorld.getRespawnData().pos();
		return new Vec3(shared.getX() + 0.5D, shared.getY(), shared.getZ() + 0.5D);
	}

	default int getPrice(BlockPos pos, T t, BlockPos or) {
		double cost = Services.CONFIG.getExpCost();
		if (Mth.equal(cost, 0.0D)) return 0;
		if (cost > 0.0D) {
			BlockPos spawn = this.savedPos(t).orElse(or);
			double dis = Math.sqrt(pos.distSqr(spawn)) / 16.0D;
			return Math.max((int) (cost * dis), 1);
		}
		return -1;
	}
}
