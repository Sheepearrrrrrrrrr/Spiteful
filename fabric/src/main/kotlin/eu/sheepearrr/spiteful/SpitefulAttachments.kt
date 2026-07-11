package eu.sheepearrr.spiteful

import eu.sheepearrr.spiteful.Constants.identifier
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.world.item.ItemStack

object SpitefulAttachments {
    val SPYGLASS_SLOT = AttachmentRegistry.create("spyglass_slot".identifier()) { builder ->
        builder.initializer { ItemStack.EMPTY }
            .syncWith(ItemStack.OPTIONAL_STREAM_CODEC, AttachmentSyncPredicate.all())
            .persistent(ItemStack.OPTIONAL_CODEC)
    }
    val USING_SPYGLASS = AttachmentRegistry.create("using_spyglass".identifier()) { builder ->
        builder.initializer { false }
            .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    }

    fun init() {
    }
}