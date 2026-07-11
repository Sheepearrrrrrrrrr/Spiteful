package eu.sheepearrr.spiteful.client

import net.minecraft.client.Minecraft
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.client.event.ClientTickEvent
import net.neoforged.neoforge.client.event.lifecycle.ClientLifecycleEvent
import net.neoforged.neoforge.client.event.lifecycle.ClientStoppingEvent

object SpitefulClientEvents {
    @JvmStatic
    @SubscribeEvent
    fun onClientTickEnd(event: ClientTickEvent.Post) {
        CommonClientObject.onClientTickEnd(Minecraft.getInstance())
    }

    @JvmStatic
    @SubscribeEvent
    fun onClientStop(event: ClientStoppingEvent) {
        SpitefulConfig.HANDLER.save()
    }
}