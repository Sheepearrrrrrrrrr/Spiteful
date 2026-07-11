package eu.sheepearrr.spiteful.client

import com.mojang.blaze3d.platform.InputConstants
import eu.sheepearrr.spiteful.Constants
import eu.sheepearrr.spiteful.Constants.identifier
import net.minecraft.client.KeyMapping
import org.lwjgl.glfw.GLFW

object SpitefulKeys {
    val CATEGORY = KeyMapping.Category(Constants.MOD_ID.identifier())
    @JvmField
    val SWAP_SPYGLASS = KeyMapping(
        "swap_spyglass".identifier().toLanguageKey("key"),
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_U,
        CATEGORY
    )
    @JvmField
    val USE_SPYGLASS = KeyMapping(
        "use".identifier().toLanguageKey("key"),
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_C,
        CATEGORY
    )
}