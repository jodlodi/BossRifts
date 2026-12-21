package io.github.jodlodi.bossrifts.platform;

import com.mojang.serialization.MapCodec;
import io.github.jodlodi.bossrifts.Constants;
import io.github.jodlodi.bossrifts.platform.services.IClientRegistryHelper;
import io.github.jodlodi.bossrifts.util.MultiSupplier;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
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
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import org.jspecify.annotations.NullMarked;

import java.util.function.Function;

@NullMarked
public class NeoForgeClientRegistryHelper implements IClientRegistryHelper {
	public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(Constants.MOD_ID);
	public static final DependentDeferredRegister.BlockEntityRenderers BLOCK_ENTITY_PROVIDERS = DependentDeferredRegister.createBlockEntityRenderers(Constants.MOD_ID);
	public static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS = DependentDeferredRegister.createParticleProviders(Constants.MOD_ID);
	public static final DependentDeferredRegister<Object, MapCodec<? extends ItemModel.Unbaked>> ITEM_MODEL_TYPES = DependentDeferredRegister.createDependent(ClientRegistries.ITEM_MODEL_TYPE, Constants.MOD_ID);
	public static final DependentDeferredRegister<Object, SelectItemModelProperty.Type<?, ?>> SELECT_ITEM_MODEL_PROPERTY_TYPES = DependentDeferredRegister.createDependent(ClientRegistries.SELECT_ITEM_MODEL_PROPERTY_TYPE, Constants.MOD_ID);
	public static final DependentDeferredRegister<Object, MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> SPECIAL_MODEL_RENDERER_TYPES = DependentDeferredRegister.createDependent(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Constants.MOD_ID);

	@Override
	public <T extends ParticleOptions, G extends ParticleType<T>> void registerParticleProvider(MultiSupplier<G> type, Function<SpriteSet, ParticleProvider<T>> function) {
		PARTICLE_PROVIDERS.register(type.id().getPath(), () -> ParticleResources.instantiateSpriteParticleRegistration(type.get(), function::apply));
	}

	@Override
	public <T extends Entity, G extends EntityType<T>> void registerEntityRenderer(MultiSupplier<G> type, EntityRendererProvider<T> renderer) {
		ENTITY_RENDERERS.register(type.id().getPath(), () -> renderer);
	}

	@Override
	public <T extends BlockEntity, S extends BlockEntityRenderState, G extends BlockEntityType<T>> void registerBlockEntityRenderer(MultiSupplier<G> type, BlockEntityRendererProvider<T, S> renderer) {
		BLOCK_ENTITY_PROVIDERS.register(type.id().getPath(), () -> renderer);
	}

	@Override
	public <T extends ItemModel.Unbaked> void registerItemModelType(Identifier identifier, MapCodec<T> mapCodec) {
		ITEM_MODEL_TYPES.register(identifier.getPath(), () -> mapCodec);
	}

	@Override
	public void registerItemModelPropertyType(Identifier identifier, SelectItemModelProperty.Type<?, ?> type) {
		SELECT_ITEM_MODEL_PROPERTY_TYPES.register(identifier.getPath(), () -> type);
	}

	@Override
	public <T extends SpecialModelRenderer.Unbaked<?>> void registerSpecialModelRenderer(Identifier identifier, MapCodec<T> mapCodec) {
		SPECIAL_MODEL_RENDERER_TYPES.register(identifier.getPath(), () -> mapCodec);
	}
}