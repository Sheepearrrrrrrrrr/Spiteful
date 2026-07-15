package eu.sheepearrr.spiteful.client.datagen.translation

import eu.sheepearrr.spiteful.Constants
import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.SpitefulTags
import eu.sheepearrr.spiteful.client.SpitefulKeys
import eu.sheepearrr.spiteful.mixin.accessor.KeyMappingAccessor
import net.minecraft.client.KeyMapping
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.LanguageProvider

class SpitefulEnglishLanguageProvider(output: PackOutput) : LanguageProvider(output, Constants.MOD_ID, "en_us") {
    companion object {
        fun LanguageProvider.add(mapping: KeyMapping, name: String) {
            this.add((mapping as KeyMappingAccessor).`spiteful$getName`(), name)
        }

        fun LanguageProvider.add(category: KeyMapping.Category, name: String) {
            this.add(category.id.toLanguageKey("key.category"), name)
        }

        fun LanguageProvider.addBool(key: String, prefix: String, translation: Pair<String, String>) {
            this.add("$key.true".identifier().toLanguageKey(prefix), translation.first)
            this.add("$key.false".identifier().toLanguageKey(prefix), translation.second)
        }
    }

    override fun addTranslations() {
        this.add(SpitefulTags.SPYGLASSES, "Spyglasses")
        this.add(SpitefulKeys.CATEGORY, "Spiteful")
        this.add(SpitefulKeys.SWAP_SPYGLASS, "Swap Item With Spyglass Slot")
        this.add(SpitefulKeys.USE_SPYGLASS, "Use Spyglass in Spyglass Slot")
        
        // Config translations
        this.add("title".identifier().toLanguageKey("config"), "Spiteful Config")
        this.add("category.misc".identifier().toLanguageKey("config"), "Misc")
        this.add("category.misc.tooltip".identifier().toLanguageKey("config"), "Miscellaneous properties")
        this.add("category.misc.zoom".identifier().toLanguageKey("config"), "Zoom")
        this.add("category.misc.zoom.description".identifier().toLanguageKey("config"), "Properties of zooming while scoping")
        this.add("category.misc.zoom.minimum".identifier().toLanguageKey("config"), "Minimum zoom amount")
        this.add("category.misc.zoom.minimum.description".identifier().toLanguageKey("config"), "The starting value and most zoomed out value (in percentages)")
        this.add("category.misc.zoom.maximum".identifier().toLanguageKey("config"), "Maximum zoom amount")
        this.add("category.misc.zoom.maximum.description".identifier().toLanguageKey("config"), "The most zoomed in value (in percentages)")
        this.add("category.misc.zoom.step".identifier().toLanguageKey("config"), "Zooming step")
        this.add("category.misc.zoom.step.description".identifier().toLanguageKey("config"), "The amount you zoom with each scroll (in percentages)")
        this.add("category.gui".identifier().toLanguageKey("config"), "GUI")
        this.add("category.gui.tooltip".identifier().toLanguageKey("config"), "Properties of various GUI elements")
        this.add("category.gui.hud".identifier().toLanguageKey("config"), "HUD")
        this.add("category.gui.hud.description".identifier().toLanguageKey("config"), "Properties of the HUD elements added")
        this.add("category.gui.hud.show".identifier().toLanguageKey("config"), "Show HUD elements")
        this.add("category.gui.hud.show.description".identifier().toLanguageKey("config"), "Whether to show the spyglass slot's contents like the offhand")
        this.addBool("category.gui.hud.show", "config", "Shown" to "Hidden")
        this.add("category.gui.hud.position".identifier().toLanguageKey("config"), "HUD positions")
        this.add("category.gui.hud.position.description".identifier().toLanguageKey("config"), "The position offsets of the spyglass slot when it is rendered on the hud")
        this.add("category.gui.hud.position.edit".identifier().toLanguageKey("config"), "Edit")
        this.add("category.gui.hud.position.screen".identifier().toLanguageKey("config"), "Editing HUD Positions")
        this.add("category.gui.hud.position.screen.exit".identifier().toLanguageKey("config"), "Exit")
        this.add("category.gui.hud.position.screen.exit.tooltip".identifier().toLanguageKey("config"), "Return to the previous screen")
        this.add("category.gui.hud.position.screen.arm".identifier().toLanguageKey("config"), "Cycle arm")
        this.add("category.gui.hud.position.screen.arm.tooltip".identifier().toLanguageKey("config"), "Cycles the offset editor of which arm the offhand is")
        this.add("category.gui.hud.position.screen.reset".identifier().toLanguageKey("config"), "Reset")
        this.add("category.gui.hud.position.screen.reset.tooltip".identifier().toLanguageKey("config"), "Resets the offset to the last saved value")
        this.add("category.gui.hud.position.screen.save".identifier().toLanguageKey("config"), "Save")
        this.add("category.gui.hud.position.screen.save.tooltip".identifier().toLanguageKey("config"), "Saves this offset")
        this.add("category.gui.hud.position.screen.arm.text".identifier().toLanguageKey("config"), "Selected offhand arm: %s")
        this.add("category.gui.hud.sprites.left".identifier().toLanguageKey("config"), "Left HUD spyglass slot")
        this.add("category.gui.hud.sprites.left.description".identifier().toLanguageKey("config"), "The identifier of the hotbar sprites used by the spyglass slot when offhand is left")
        this.add("category.gui.hud.sprites.right".identifier().toLanguageKey("config"), "Right HUD spyglass slot")
        this.add("category.gui.hud.sprites.right.description".identifier().toLanguageKey("config"), "The identifier of the hotbar sprites used by the spyglass slot when offhand is right")
        this.add("category.gui.hud.spyglass_overlay".identifier().toLanguageKey("config"), "Spyglass Overlay")
        this.add("category.gui.hud.spyglass_overlay.description".identifier().toLanguageKey("config"), "Whether to show the spyglass overlay when scoping")
        this.addBool("category.gui.hud.spyglass_overlay", "config", "Shown" to "Hidden")
        this.add("category.gui.hud.spyglass_overlay_sprite".identifier().toLanguageKey("config"), "Spyglass Scope Sprite")
        this.add("category.gui.hud.spyglass_overlay_sprite.description".identifier().toLanguageKey("config"), "The sprite used by the spyglass scope overlay")
        this.add("category.gui.hud.spyglass_overlay_frame".identifier().toLanguageKey("config"), "Spyglass Frame Color")
        this.add("category.gui.hud.spyglass_overlay_frame.description".identifier().toLanguageKey("config"), "The color of the frame surrounding the spyglass scope overlay sprite when scoping")
        this.add("category.gui.screens".identifier().toLanguageKey("config"), "Screens")
        this.add("category.gui.screens.spyglass_empty_sprite".identifier().toLanguageKey("config"), "Empty Spyglass Sprite")
        this.add("category.gui.screens.spyglass_empty_sprite.description".identifier().toLanguageKey("config"), "The sprite overlayed over the spyglass slot in the inventory when it is empty")
        this.add("category.gui.screens.position".identifier().toLanguageKey("config"), "Slot Positions")
        this.add("category.gui.screens.position.description".identifier().toLanguageKey("config"), "The position offset of the spyglass slot when it is rendered in the inventory")
        this.add("category.gui.screens.position.edit".identifier().toLanguageKey("config"), "Edit")
        this.add("category.gui.screens.position.screen".identifier().toLanguageKey("config"), "Editing Slot Positions")
        this.add("category.gui.screens.position.screen.exit".identifier().toLanguageKey("config"), "Exit")
        this.add("category.gui.screens.position.screen.exit.tooltip".identifier().toLanguageKey("config"), "Return to the previous screen")
        this.add("category.gui.screens.position.screen.gamemode".identifier().toLanguageKey("config"), "Cycle Gamemode")
        this.add("category.gui.screens.position.screen.gamemode.tooltip".identifier().toLanguageKey("config"), "Cycles between editing the Creative Mode and Survival Mode slot positions")
        this.add("category.gui.screens.position.screen.reset".identifier().toLanguageKey("config"), "Reset")
        this.add("category.gui.screens.position.screen.reset.tooltip".identifier().toLanguageKey("config"), "Resets the offset to the last saved value")
        this.add("category.gui.screens.position.screen.save".identifier().toLanguageKey("config"), "Save")
        this.add("category.gui.screens.position.screen.save.tooltip".identifier().toLanguageKey("config"), "Saves this offset")
        this.add("category.gui.screens.position.screen.gamemode.text".identifier().toLanguageKey("config"), "Gamemode: %s")
        this.add("category.gui.screens.spyglass_sprite".identifier().toLanguageKey("config"), "Slot Sprite")
        this.add("category.gui.screens.spyglass_sprite.description".identifier().toLanguageKey("config"), "The sprite the spyglass slot uses in the inventory")

        Constants.LOGGER.info("Added translations to English language provider for mod {}.", Constants.MOD_ID)
    }
}