package eu.sheepearrr.spiteful.networking

import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.platform.Services
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.world.entity.player.Player

class ServerboundUsingSpyglassPayload(val value: Boolean) : CustomPacketPayload {
    companion object {
        val ID = "using_spyglass".identifier()
        val TYPE = CustomPacketPayload.Type<ServerboundUsingSpyglassPayload>(ID)
        val STREAM_CODEC = StreamCodec.composite(ByteBufCodecs.BOOL, ServerboundUsingSpyglassPayload::value, ::ServerboundUsingSpyglassPayload)
    }

    override fun type(): CustomPacketPayload.Type<out CustomPacketPayload> = TYPE

    fun handle(player: Player) {
        if (!player.isUsingItem && player.containerMenu == player.inventoryMenu && !Services.PLATFORM.getSpyglassSlot(player).isEmpty)
            Services.PLATFORM.setUsingSpyglass(player, this.value)
    }
}