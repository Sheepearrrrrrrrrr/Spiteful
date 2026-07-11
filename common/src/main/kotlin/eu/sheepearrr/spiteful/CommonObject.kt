package eu.sheepearrr.spiteful

import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.platform.Services
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent

object CommonObject {
    fun init() {
        Constants.LOGGER.info("Initialized Common object for {} in environment {}/{}.", Constants.MOD_ID, Services.PLATFORM.getPlatformName(),
            Services.PLATFORM.getEnvironmentName())
    }

    fun String.translate(prefix: String) : MutableComponent = Component.translatable(this.identifier().toLanguageKey(prefix))
}