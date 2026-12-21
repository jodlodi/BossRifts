package io.github.jodlodi.bossrifts.platform;

import com.mojang.serialization.MapCodec;
import io.github.jodlodi.bossrifts.platform.services.IClientRegistryHelper;
import io.github.jodlodi.bossrifts.util.MultiSupplier;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jspecify.annotations.NullMarked;

import java.util.function.Function;

@NullMarked
public class FabricClientRegistryHelper implements IClientRegistryHelper {

	@Override
	public <T extends ParticleOptions, G extends ParticleType<T>> void registerParticleProvider(MultiSupplier<G> type, Function<SpriteSet, ParticleProvider<T>> function) {
		ParticleResources.MutableSpriteSet spriteSet = new ParticleResources.MutableSpriteSet();
		ResourceKey<ParticleProvider<?>> key = ParticleResources.particleTypeKey(type.get());
		ParticleResources.SPRITE_SETS.put(key, spriteSet);
		Registry.register(BuiltInClientRegistries.PARTICLE_PROVIDER, key, function.apply(spriteSet));
	}

	@Override
	public <T extends Entity, G extends EntityType<T>> void registerEntityRenderer(MultiSupplier<G> type, EntityRendererProvider<T> renderer) {
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, type.get(), renderer);
	}

	@Override
	public <T extends BlockEntity, S extends BlockEntityRenderState, G extends BlockEntityType<T>> void registerBlockEntityRenderer(MultiSupplier<G> type, BlockEntityRendererProvider<T, S> renderer) {
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, type.id(), renderer);
	}

	@Override
	public <T extends ItemModel.Unbaked> void registerItemModelType(Identifier identifier, MapCodec<T> mapCodec) {
		Registry.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, identifier, mapCodec);
	}

	@Override
	public void registerItemModelPropertyType(Identifier identifier, SelectItemModelProperty.Type<?, ?> type) {
		Registry.register(BuiltInClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, identifier, type);
	}

	@Override
	public <T extends SpecialModelRenderer.Unbaked<?>> void registerSpecialModelRenderer(Identifier identifier, MapCodec<T> mapCodec) {
		Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, identifier, mapCodec);
	}
}