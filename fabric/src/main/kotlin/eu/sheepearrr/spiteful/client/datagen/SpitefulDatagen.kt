package eu.sheepearrr.spiteful.client.datagen

import eu.sheepearrr.spiteful.client.datagen.translation.SpitefulEnglishLanguageProvider
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator

object SpitefulDatagen : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack = fabricDataGenerator.createPack()
        pack.addProvider(::SpitefulItemTags)

        pack.addProvider(::SpitefulEnglishLanguageProvider)
    }
}