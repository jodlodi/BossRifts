package io.github.jodlodi.bossrifts;

import io.github.jodlodi.bossrifts.client.CommonClient;
import io.github.jodlodi.bossrifts.platform.NeoForgeClientRegistryHelper;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class ClientBossRifts {
	public ClientBossRifts(IEventBus bus, ModContainer container) {
		CommonClient.init();
		NeoForgeClientRegistryHelper.ENTITY_RENDERERS.register(bus);
		NeoForgeClientRegistryHelper.BLOCK_ENTITY_PROVIDERS.register(bus);
		NeoForgeClientRegistryHelper.PARTICLE_PROVIDERS.register(bus);
		NeoForgeClientRegistryHelper.ITEM_MODEL_TYPES.register(bus);
		NeoForgeClientRegistryHelper.SELECT_ITEM_MODEL_PROPERTY_TYPES.register(bus);
		NeoForgeClientRegistryHelper.SPECIAL_MODEL_RENDERER_TYPES.register(bus);
	}
}
