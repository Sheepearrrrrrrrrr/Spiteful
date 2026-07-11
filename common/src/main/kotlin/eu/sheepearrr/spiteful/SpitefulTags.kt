package eu.sheepearrr.spiteful

import eu.sheepearrr.spiteful.Constants.platformTag
import net.minecraft.core.registries.Registries
import net.minecraft.tags.TagKey

object SpitefulTags {
    @JvmField
    val SPYGLASSES = TagKey.create(Registries.ITEM, "spyglasses".platformTag())
}