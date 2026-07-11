package eu.sheepearrr.spiteful

import eu.sheepearrr.spiteful.networking.ServerboundSwapSpyglassPayload
import eu.sheepearrr.spiteful.networking.ServerboundUsingSpyglassPayload
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent

object SpitefulEvents {
    @JvmStatic
    @SubscribeEvent
    fun registerPayloads(event: RegisterPayloadHandlersEvent) {
        val registrar = event.registrar("1")
        registrar.playToServer(ServerboundSwapSpyglassPayload.TYPE, ServerboundSwapSpyglassPayload.STREAM_CODEC) { payload, context ->
            context.enqueueWork { payload.handle(context.player()) }
        }
        registrar.playToServer(ServerboundUsingSpyglassPayload.TYPE, ServerboundUsingSpyglassPayload.STREAM_CODEC) { payload, context ->
            context.enqueueWork { payload.handle(context.player()) }
        }
    }
}