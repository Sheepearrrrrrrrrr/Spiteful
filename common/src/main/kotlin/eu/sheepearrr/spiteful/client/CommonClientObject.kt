package eu.sheepearrr.spiteful.client

import eu.sheepearrr.spiteful.networking.ServerboundUsingSpyglassPayload
import eu.sheepearrr.spiteful.platform.Services
import net.minecraft.client.Minecraft
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket

object CommonClientObject {
    @JvmField
    var isUsingSpyglass = false
    @JvmField
    var zoomAmount = 0

    fun init() {
    }

    fun onClientTickEnd(client: Minecraft) {
        client.player?.let { player ->
            isUsingSpyglass = SpitefulKeys.USE_SPYGLASS.isDown && !player.isUsingItem && client.gui.screen() == null && !Services.PLATFORM.getSpyglassSlot(player).isEmpty
            if (isUsingSpyglass == Services.PLATFORM.isUsingSpyglass(player))
                return
            client.connection!!.send(ServerboundCustomPayloadPacket(ServerboundUsingSpyglassPayload(isUsingSpyglass)))
            if (!isUsingSpyglass)
                zoomAmount = 0
            else if (zoomAmount == 0)
                zoomAmount = Services.PLATFORM.getMinimumZoom()
        }
    }
}