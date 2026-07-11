package eu.sheepearrr.spiteful

import net.minecraft.resources.Identifier
import org.slf4j.LoggerFactory

object Constants {
    const val MOD_ID = "spiteful"
    const val MOD_NAME = "Spiteful"
    @JvmField
    val LOGGER = LoggerFactory.getLogger(MOD_NAME)

    fun String.identifier() : Identifier = Identifier.fromNamespaceAndPath(MOD_ID, this)
    fun String.identifier(namespace: String) : Identifier = Identifier.fromNamespaceAndPath(namespace, this)
    fun String.vanilla() : Identifier = Identifier.withDefaultNamespace(this)
    fun String.platformTag() : Identifier = Identifier.fromNamespaceAndPath("c", this)
}