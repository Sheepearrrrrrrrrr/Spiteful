package eu.sheepearrr.spiteful.platform

import eu.sheepearrr.spiteful.Constants
import eu.sheepearrr.spiteful.platform.services.PlatformHelper
import java.util.ServiceLoader

object Services {
    @JvmField
    val PLATFORM = load(PlatformHelper::class.java)

    fun <T> load(clazz: Class<T>) : T {
        val loadedService = ServiceLoader.load(clazz, Services::class.java.classLoader)
            .findFirst()
            .orElseThrow { NullPointerException("Failed to load service for ${clazz.name}") }
        Constants.LOGGER.debug("Successfully loaded {} for service {}", loadedService, clazz)
        return loadedService
    }
}