package eu.sheepearrr.spiteful

import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.ModContainer
import net.neoforged.fml.common.Mod

@Mod(Constants.MOD_ID)
class Spiteful(modBus: IEventBus, container: ModContainer) {
    init {
        Constants.LOGGER.info("Initializing NeoForge class for mod {}.", Constants.MOD_ID)
        CommonObject.init()
        SpitefulAttachments.ATTACHMENT_TYPES.register(modBus)
        modBus.register(SpitefulEvents::class.java)
    }
}