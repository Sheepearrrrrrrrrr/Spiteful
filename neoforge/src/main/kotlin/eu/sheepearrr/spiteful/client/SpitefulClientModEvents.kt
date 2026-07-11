package eu.sheepearrr.spiteful.client

import eu.sheepearrr.spiteful.Constants
import eu.sheepearrr.spiteful.client.datagen.SpitefulItemTags
import eu.sheepearrr.spiteful.client.datagen.translation.SpitefulEnglishLanguageProvider
import net.minecraft.core.RegistrySetBuilder
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent
import net.neoforged.neoforge.data.event.GatherDataEvent

object SpitefulClientModEvents {
    @JvmStatic
    @SubscribeEvent
    fun registerBindings(event: RegisterKeyMappingsEvent) {
        event.registerCategory(SpitefulKeys.CATEGORY)
        event.register(SpitefulKeys.SWAP_SPYGLASS)
        event.register(SpitefulKeys.USE_SPYGLASS)
    }

    @JvmStatic
    @SubscribeEvent
    fun gatherData(event: GatherDataEvent.Client) {
        event.createDatapackRegistryObjects(RegistrySetBuilder())
        event.createProvider(::SpitefulItemTags)
        event.createProvider(::SpitefulEnglishLanguageProvider)
        Constants.LOGGER.info("Created datagen providers for {}.", Constants.MOD_ID)
    }
}