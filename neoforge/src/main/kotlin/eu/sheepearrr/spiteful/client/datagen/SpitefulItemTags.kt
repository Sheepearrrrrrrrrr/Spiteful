package eu.sheepearrr.spiteful.client.datagen

import eu.sheepearrr.spiteful.Constants
import eu.sheepearrr.spiteful.SpitefulTags
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.minecraft.references.ItemIds
import net.neoforged.neoforge.common.data.ItemTagsProvider
import java.util.concurrent.CompletableFuture

class SpitefulItemTags(output: PackOutput, lookupProvider: CompletableFuture<HolderLookup.Provider>) : ItemTagsProvider(output, lookupProvider, Constants.MOD_ID) {
    override fun addTags(lookupProvider: HolderLookup.Provider) {
        this.tag(SpitefulTags.SPYGLASSES)
            .add(ItemIds.SPYGLASS)
        Constants.LOGGER.info("Added tags to item tag provider for mod {}.", Constants.MOD_ID)
    }
}