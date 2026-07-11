package eu.sheepearrr.spiteful.client

import eu.sheepearrr.spiteful.client.config.SpitefulConfig
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.minecraft.client.KeyMapping

object SpitefulClient : ClientModInitializer {
    override fun onInitializeClient() {
        SpitefulConfig.init()
        CommonClientObject.init()
        KeyMapping.Category.register(SpitefulKeys.CATEGORY.id)
        KeyMappingHelper.registerKeyMapping(SpitefulKeys.SWAP_SPYGLASS)
        KeyMappingHelper.registerKeyMapping(SpitefulKeys.USE_SPYGLASS)
    }
}