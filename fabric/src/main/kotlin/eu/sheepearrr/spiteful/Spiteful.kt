package eu.sheepearrr.spiteful

import eu.sheepearrr.spiteful.client.CommonClientObject
import eu.sheepearrr.spiteful.networking.ServerboundSwapSpyglassPayload
import eu.sheepearrr.spiteful.networking.ServerboundUsingSpyglassPayload
import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking

object Spiteful : ModInitializer {
    override fun onInitialize() {
        Constants.LOGGER.info("Initializing Fabric object for mod {}.", Constants.MOD_ID)
        CommonObject.init()
        SpitefulAttachments.init()
        PayloadTypeRegistry.serverboundPlay().register(ServerboundSwapSpyglassPayload.TYPE, ServerboundSwapSpyglassPayload.STREAM_CODEC)
        PayloadTypeRegistry.serverboundPlay().register(ServerboundUsingSpyglassPayload.TYPE, ServerboundUsingSpyglassPayload.STREAM_CODEC)
        ServerPlayNetworking.registerGlobalReceiver(ServerboundSwapSpyglassPayload.TYPE) { payload, context -> payload.handle(context.player()) }
        ServerPlayNetworking.registerGlobalReceiver(ServerboundUsingSpyglassPayload.TYPE) { payload, context -> payload.handle(context.player()) }
        ClientTickEvents.END_CLIENT_TICK.register(CommonClientObject::onClientTickEnd)
    }
}