package io.github.jodlodi.bossrifts.platform.services;

import com.mojang.serialization.MapCodec;
import io.github.jodlodi.bossrifts.util.MultiSupplier;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.properties.select.SelectItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jspecify.annotations.NullMarked;

import java.util.function.Function;

@NullMarked
public interface IClientRegistryHelper {

	<T extends ParticleOptions, G extends ParticleType<T>> void registerParticleProvider(MultiSupplier<G> type, Function<SpriteSet, ParticleProvider<T>> function);

	<T extends Entity, G extends EntityType<T>> void registerEntityRenderer(MultiSupplier<G> type, EntityRendererProvider<T> renderer);

	<T extends BlockEntity, S extends BlockEntityRenderState, G extends BlockEntityType<T>> void registerBlockEntityRenderer(MultiSupplier<G> type, BlockEntityRendererProvider<T, S> renderer);

	<T extends ItemModel.Unbaked> void registerItemModelType(Identifier identifier, MapCodec<T> mapCodec);

	void registerItemModelPropertyType(Identifier identifier, SelectItemModelProperty.Type<?, ?> type);

	<T extends SpecialModelRenderer.Unbaked<?>> void registerSpecialModelRenderer(Identifier identifier, MapCodec<T> mapCodec);
}
