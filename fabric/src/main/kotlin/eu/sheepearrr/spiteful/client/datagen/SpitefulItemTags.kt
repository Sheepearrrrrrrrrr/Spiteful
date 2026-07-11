package eu.sheepearrr.spiteful.client.datagen

import eu.sheepearrr.spiteful.SpitefulTags
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider
import net.minecraft.core.HolderLookup
import net.minecraft.references.ItemIds
import java.util.concurrent.CompletableFuture

class SpitefulItemTags(output: FabricPackOutput, registryLookup: CompletableFuture<HolderLookup.Provider>) : FabricTagsProvider.ItemTagsProvider(output, registryLookup) {
    override fun addTags(registries: HolderLookup.Provider) {
        this.tag(SpitefulTags.SPYGLASSES)
            .add(ItemIds.SPYGLASS)
    }
}