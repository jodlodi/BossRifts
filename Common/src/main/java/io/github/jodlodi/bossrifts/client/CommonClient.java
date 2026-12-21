package io.github.jodlodi.bossrifts.client;

import io.github.jodlodi.bossrifts.client.rift.AnimatedItemModel;
import io.github.jodlodi.bossrifts.client.rift.RiftEntityRenderer;
import io.github.jodlodi.bossrifts.client.rift.RiftItemRenderer;
import io.github.jodlodi.bossrifts.platform.Services;
import io.github.jodlodi.bossrifts.registry.ModBlockEntities;
import io.github.jodlodi.bossrifts.registry.ModEntities;
import io.github.jodlodi.bossrifts.registry.ModParticles;
import net.minecraft.client.particle.SmokeParticle;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class CommonClient {

	public static void init() {
		Services.CLIENT_REGISTRY.registerParticleProvider(ModParticles.RIFT_SMOKE, SmokeParticle.Provider::new);
		Services.CLIENT_REGISTRY.registerEntityRenderer(ModEntities.BOSS_RIFT, RiftEntityRenderer::new);
		Services.CLIENT_REGISTRY.registerBlockEntityRenderer(ModBlockEntities.RIFT_AGGREGATOR, RiftAggregatorRenderer::new);
		Services.CLIENT_REGISTRY.registerItemModelType(AnimatedItemModel.ID, AnimatedItemModel.MAP_CODEC);
		Services.CLIENT_REGISTRY.registerItemModelPropertyType(V2ModelProperty.ID, V2ModelProperty.TYPE);
		Services.CLIENT_REGISTRY.registerSpecialModelRenderer(RiftItemRenderer.Unbaked.ID, RiftItemRenderer.Unbaked.MAP_CODEC);
	}
}
