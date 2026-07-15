package eu.sheepearrr.spiteful.client.datagen.translation

import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.SpitefulTags
import eu.sheepearrr.spiteful.client.SpitefulKeys
import eu.sheepearrr.spiteful.mixin.accessor.KeyMappingAccessor
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.client.KeyMapping
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class SpitefulEnglishLanguageProvider(output: FabricPackOutput, registryLookup: CompletableFuture<HolderLookup.Provider>) : FabricLanguageProvider(output, "en_us", registryLookup) {
    companion object {
        fun TranslationBuilder.add(mapping: KeyMapping, value: String) {
            this.add((mapping as KeyMappingAccessor).`spiteful$getName`(), value)
        }

        fun TranslationBuilder.add(category: KeyMapping.Category, value: String) {
            this.add(category.id.toLanguageKey("key.category"), value)
        }

        fun TranslationBuilder.addBool(key: String, prefix: String, translation: Pair<String, String>) {
            this.add("$key.true".identifier().toLanguageKey(prefix), translation.first)
            this.add("$key.false".identifier().toLanguageKey(prefix), translation.second)
        }
    }

    override fun generateTranslations(
        registryLookup: HolderLookup.Provider,
        builder: TranslationBuilder
    ) {
        builder.add(SpitefulTags.SPYGLASSES, "Spyglasses")
        builder.add(SpitefulKeys.CATEGORY, "Spiteful")
        builder.add(SpitefulKeys.SWAP_SPYGLASS, "Swap Item With Spyglass Slot")
        builder.add(SpitefulKeys.USE_SPYGLASS, "Use Spyglass in Spyglass Slot")

        // Config translations
        builder.add("title".identifier().toLanguageKey("config"), "Spiteful Config")
        builder.add("category.misc".identifier().toLanguageKey("config"), "Misc")
        builder.add("category.misc.tooltip".identifier().toLanguageKey("config"), "Miscellaneous properties")
        builder.add("category.misc.zoom".identifier().toLanguageKey("config"), "Zoom")
        builder.add("category.misc.zoom.description".identifier().toLanguageKey("config"), "Properties of zooming while scoping")
        builder.add("category.misc.zoom.minimum".identifier().toLanguageKey("config"), "Minimum zoom amount")
        builder.add("category.misc.zoom.minimum.description".identifier().toLanguageKey("config"), "The starting value and most zoomed out value (in percentages)")
        builder.add("category.misc.zoom.maximum".identifier().toLanguageKey("config"), "Maximum zoom amount")
        builder.add("category.misc.zoom.maximum.description".identifier().toLanguageKey("config"), "The most zoomed in value (in percentages)")
        builder.add("category.misc.zoom.step".identifier().toLanguageKey("config"), "Zooming step")
        builder.add("category.misc.zoom.step.description".identifier().toLanguageKey("config"), "The amount you zoom with each scroll (in percentages)")
        builder.add("category.gui".identifier().toLanguageKey("config"), "GUI")
        builder.add("category.gui.tooltip".identifier().toLanguageKey("config"), "Properties of various GUI elements")
        builder.add("category.gui.hud".identifier().toLanguageKey("config"), "HUD")
        builder.add("category.gui.hud.description".identifier().toLanguageKey("config"), "Properties of the HUD elements added")
        builder.add("category.gui.hud.show".identifier().toLanguageKey("config"), "Show HUD elements")
        builder.add("category.gui.hud.show.description".identifier().toLanguageKey("config"), "Whether to show the spyglass slot's contents like the offhand")
        builder.addBool("category.gui.hud.show", "config", "Shown" to "Hidden")
        builder.add("category.gui.hud.position".identifier().toLanguageKey("config"), "HUD positions")
        builder.add("category.gui.hud.position.description".identifier().toLanguageKey("config"), "The position offsets of the spyglass slot when it is rendered on the hud")
        builder.add("category.gui.hud.position.edit".identifier().toLanguageKey("config"), "Edit")
        builder.add("category.gui.hud.position.screen".identifier().toLanguageKey("config"), "Editing HUD Positions")
        builder.add("category.gui.hud.position.screen.exit".identifier().toLanguageKey("config"), "Exit")
        builder.add("category.gui.hud.position.screen.exit.tooltip".identifier().toLanguageKey("config"), "Return to the previous screen")
        builder.add("category.gui.hud.position.screen.arm".identifier().toLanguageKey("config"), "Cycle arm")
        builder.add("category.gui.hud.position.screen.arm.tooltip".identifier().toLanguageKey("config"), "Cycles the offset editor of which arm the offhand is")
        builder.add("category.gui.hud.position.screen.reset".identifier().toLanguageKey("config"), "Reset")
        builder.add("category.gui.hud.position.screen.reset.tooltip".identifier().toLanguageKey("config"), "Resets the offset to the last saved value")
        builder.add("category.gui.hud.position.screen.save".identifier().toLanguageKey("config"), "Save")
        builder.add("category.gui.hud.position.screen.save.tooltip".identifier().toLanguageKey("config"), "Saves this offset")
        builder.add("category.gui.hud.position.screen.arm.text".identifier().toLanguageKey("config"), "Selected offhand arm: %s")
        builder.add("category.gui.hud.sprites.left".identifier().toLanguageKey("config"), "Left HUD spyglass slot")
        builder.add("category.gui.hud.sprites.left.description".identifier().toLanguageKey("config"), "The identifier of the hotbar sprites used by the spyglass slot when offhand is left")
        builder.add("category.gui.hud.sprites.right".identifier().toLanguageKey("config"), "Right HUD spyglass slot")
        builder.add("category.gui.hud.sprites.right.description".identifier().toLanguageKey("config"), "The identifier of the hotbar sprites used by the spyglass slot when offhand is right")
        builder.add("category.gui.hud.spyglass_overlay".identifier().toLanguageKey("config"), "Spyglass Overlay")
        builder.add("category.gui.hud.spyglass_overlay.description".identifier().toLanguageKey("config"), "Whether to show the spyglass overlay when scoping")
        builder.addBool("category.gui.hud.spyglass_overlay", "config", "Shown" to "Hidden")
        builder.add("category.gui.hud.spyglass_overlay_sprite".identifier().toLanguageKey("config"), "Spyglass Scope Sprite")
        builder.add("category.gui.hud.spyglass_overlay_sprite.description".identifier().toLanguageKey("config"), "The sprite used by the spyglass scope overlay")
        builder.add("category.gui.hud.spyglass_overlay_frame".identifier().toLanguageKey("config"), "Spyglass Frame Color")
        builder.add("category.gui.hud.spyglass_overlay_frame.description".identifier().toLanguageKey("config"), "The color of the frame surrounding the spyglass scope overlay sprite when scoping")
        builder.add("category.gui.screens".identifier().toLanguageKey("config"), "Screens")
        builder.add("category.gui.screens.spyglass_empty_sprite".identifier().toLanguageKey("config"), "Empty Spyglass Sprite")
        builder.add("category.gui.screens.spyglass_empty_sprite.description".identifier().toLanguageKey("config"), "The sprite overlayed over the spyglass slot in the inventory when it is empty")
        builder.add("category.gui.screens.position".identifier().toLanguageKey("config"), "Slot Positions")
        builder.add("category.gui.screens.position.description".identifier().toLanguageKey("config"), "The position offset of the spyglass slot when it is rendered in the inventory")
        builder.add("category.gui.screens.position.edit".identifier().toLanguageKey("config"), "Edit")
        builder.add("category.gui.screens.position.screen".identifier().toLanguageKey("config"), "Editing Slot Positions")
        builder.add("category.gui.screens.position.screen.exit".identifier().toLanguageKey("config"), "Exit")
        builder.add("category.gui.screens.position.screen.exit.tooltip".identifier().toLanguageKey("config"), "Return to the previous screen")
        builder.add("category.gui.screens.position.screen.gamemode".identifier().toLanguageKey("config"), "Cycle Gamemode")
        builder.add("category.gui.screens.position.screen.gamemode.tooltip".identifier().toLanguageKey("config"), "Cycles between editing the Creative Mode and Survival Mode slot positions")
        builder.add("category.gui.screens.position.screen.reset".identifier().toLanguageKey("config"), "Reset")
        builder.add("category.gui.screens.position.screen.reset.tooltip".identifier().toLanguageKey("config"), "Resets the offset to the last saved value")
        builder.add("category.gui.screens.position.screen.save".identifier().toLanguageKey("config"), "Save")
        builder.add("category.gui.screens.position.screen.save.tooltip".identifier().toLanguageKey("config"), "Saves this offset")
        builder.add("category.gui.screens.position.screen.gamemode.text".identifier().toLanguageKey("config"), "Gamemode: %s")
        builder.add("category.gui.screens.spyglass_sprite".identifier().toLanguageKey("config"), "Slot Sprite")
        builder.add("category.gui.screens.spyglass_sprite.description".identifier().toLanguageKey("config"), "The sprite the spyglass slot uses in the inventory")
    }
}