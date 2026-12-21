package io.github.jodlodi.bossrifts.client;

import io.github.jodlodi.bossrifts.client.rift.iRiftRenderer;
import io.github.jodlodi.bossrifts.platform.FabricNetworkHelper;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class ClientInit implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		CommonClient.init();

		ModelLayerRegistry.registerModelLayer(iRiftRenderer.BOSS_RIFT_MODEL, iRiftRenderer::createBodyLayer);
		ModelLayerRegistry.registerModelLayer(RiftAggregatorRenderer.AGGREGATOR_RIFT_MODEL, RiftAggregatorRenderer::createLayer);

		FabricNetworkHelper.ModPacketHandler.init();

		ModelLoadingPlugin.register(new ModModelLoadingPlugin());
	}
}
