package io.github.jodlodi.bossrifts.events;

import io.github.jodlodi.bossrifts.Constants;
import io.github.jodlodi.bossrifts.client.RiftAggregatorRenderer;
import io.github.jodlodi.bossrifts.client.rift.iRiftRenderer;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import org.jspecify.annotations.NullMarked;

@NullMarked
@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public class ClientSetupListener {
	public static final StandaloneModelKey<QuadCollection> KEY = new StandaloneModelKey<>(iRiftRenderer.PEARL_ITEM_MODEL::toDebugFileName);

	@SubscribeEvent
	public static void onClientSetup(FMLClientSetupEvent event) {
		//CommonClient.init();//FIXME check
	}

	@SubscribeEvent
	public static void registerStandalone(ModelEvent.RegisterStandalone event) {
		event.register(KEY, SimpleUnbakedStandaloneModel.quadCollection(iRiftRenderer.PEARL_ITEM_MODEL));
	}

	@SubscribeEvent
	public static void layerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(iRiftRenderer.BOSS_RIFT_MODEL, iRiftRenderer::createBodyLayer);
		event.registerLayerDefinition(RiftAggregatorRenderer.AGGREGATOR_RIFT_MODEL, RiftAggregatorRenderer::createLayer);
	}
}