package eu.sheepearrr.spiteful

import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.util.ExtraCodecs
import net.minecraft.world.item.ItemStack
import net.neoforged.neoforge.attachment.AttachmentType
import net.neoforged.neoforge.registries.DeferredRegister
import net.neoforged.neoforge.registries.NeoForgeRegistries
import java.util.Optional

object SpitefulAttachments {
    val ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Constants.MOD_ID)
    val SPYGLASS_SLOT = ATTACHMENT_TYPES.register("spyglass_slot") { _ ->
        AttachmentType.builder { _ -> ItemStack.EMPTY }
            .serialize(ItemStack.OPTIONAL_CODEC.fieldOf("item"))
            .sync(ItemStack.OPTIONAL_STREAM_CODEC)
            .build()
    }
    val USING_SPYGLASS = ATTACHMENT_TYPES.register("using_spyglass") { _ ->
        AttachmentType.builder { _ -> false }
            .sync(ByteBufCodecs.BOOL)
            .build()
    }
}