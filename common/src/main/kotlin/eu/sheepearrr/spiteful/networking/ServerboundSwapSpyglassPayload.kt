package eu.sheepearrr.spiteful.networking

import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.SpitefulTags
import eu.sheepearrr.spiteful.platform.Services
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.world.entity.player.Player

class ServerboundSwapSpyglassPayload(val slot: Int) : CustomPacketPayload {
    companion object {
        val ID = "swap_spyglass".identifier()
        val TYPE = CustomPacketPayload.Type<ServerboundSwapSpyglassPayload>(ID)
        val STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.INT, ServerboundSwapSpyglassPayload::slot, ::ServerboundSwapSpyglassPayload)
    }

    override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> = TYPE

    fun handle(player: Player) {
        if (player.isUsingItem || !(player.inventory.getItem(this.slot).`is`(SpitefulTags.SPYGLASSES) || player.inventory.getItem(this.slot).isEmpty))
            return
        val stack = Services.PLATFORM.getSpyglassSlot(player)
        Services.PLATFORM.setSpyglassSlot(player, player.inventory.getItem(this.slot))
        player.inventory.setItem(this.slot, stack)
    }
}