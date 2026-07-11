package eu.sheepearrr.spiteful.client.config

import com.google.gson.GsonBuilder
import dev.isxander.yacl3.api.ButtonOption
import dev.isxander.yacl3.api.ConfigCategory
import dev.isxander.yacl3.api.Option
import dev.isxander.yacl3.api.OptionDescription
import dev.isxander.yacl3.api.OptionGroup
import dev.isxander.yacl3.api.YetAnotherConfigLib
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder
import dev.isxander.yacl3.api.controller.ColorControllerBuilder
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder
import dev.isxander.yacl3.api.controller.StringControllerBuilder
import dev.isxander.yacl3.config.v2.api.ConfigClassHandler
import dev.isxander.yacl3.config.v2.api.SerialEntry
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder
import eu.sheepearrr.spiteful.CommonObject.translate
import eu.sheepearrr.spiteful.Constants
import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.client.screen.HudPositionEditScreen
import eu.sheepearrr.spiteful.client.screen.InventoryPositionEditScreen
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents
import net.fabricmc.loader.api.FabricLoader
import net.minecraft.client.Minecraft
import net.minecraft.network.chat.Component
import net.minecraft.world.phys.Vec2
import java.awt.Color

class SpitefulConfig {
    data class HudSpyglassPosition(var leftHand: Vec2, var rightHand: Vec2)
    data class HudSprites(var leftHand: String, var rightHand: String)
    data class InventorySpyglassPosition(var survival: Vec2, var creative: Vec2)
    companion object {
        @JvmField
        val HANDLER = ConfigClassHandler.createBuilder(SpitefulConfig::class.java)
            .id(Constants.MOD_ID.identifier())
            .serializer { config ->
                GsonConfigSerializerBuilder.create(config)
                    .setPath(FabricLoader.getInstance().configDir.resolve("spiteful.json5"))
                    .appendGsonBuilder(GsonBuilder::setPrettyPrinting)
                    .setJson5(true)
                    .build()
            }
            .build()

        fun init() {
            HANDLER.load()
            ClientLifecycleEvents.CLIENT_STOPPING.register { client -> HANDLER.save() }
        }

        fun build() : YetAnotherConfigLib =
            YetAnotherConfigLib.createBuilder()
                .title("title".translate("config"))
                .category(ConfigCategory.createBuilder()
                    .name("category.misc".translate("config"))
                    .tooltip("category.misc.tooltip".translate("config"))
                    .group(OptionGroup.createBuilder()
                        .name("category.misc.zoom".translate("config"))
                        .description(OptionDescription.of("category.misc.zoom.description".translate("config")))
                        .option(Option.createBuilder<Int>()
                            .name("category.misc.zoom.minimum".translate("config"))
                            .description(OptionDescription.of("category.misc.zoom.minimum.description".translate("config")))
                            .binding(50, { HANDLER.instance().minimumZoom }) { value -> HANDLER.instance().minimumZoom = value }
                            .controller { option ->
                                IntegerSliderControllerBuilder.create(option)
                                    .range(1, 90)
                                    .step(5)
                                    .formatValue { Component.literal("$it%") }
                            }
                            .build())
                        .option(Option.createBuilder<Int>()
                            .name("category.misc.zoom.maximum".translate("config"))
                            .description(OptionDescription.of("category.misc.zoom.maximum.description".translate("config")))
                            .binding(50, { HANDLER.instance().maximumZoom }) { value -> HANDLER.instance().maximumZoom = value }
                            .controller { option ->
                                IntegerSliderControllerBuilder.create(option)
                                    .range(1, 90)
                                    .step(5)
                                    .formatValue { Component.literal("$it%") }
                            }
                            .build())
                        .option(Option.createBuilder<Int>()
                            .name("category.misc.zoom.step".translate("config"))
                            .description(OptionDescription.of("category.misc.zoom.step.description".translate("config")))
                            .binding(5, { HANDLER.instance().zoomStep }) { value -> HANDLER.instance().zoomStep = value}
                            .controller { option ->
                                IntegerSliderControllerBuilder.create(option)
                                    .range(5, 25)
                                    .step(5)
                                    .formatValue { Component.literal("$it%") }
                            }
                            .build())
                        .build())
                    .build())
                .category(ConfigCategory.createBuilder()
                    .name("category.gui".translate("config"))
                    .tooltip("category.gui.tooltip".translate("config"))
                    .group(OptionGroup.createBuilder()
                        .name("category.gui.hud".translate("config"))
                        .description(OptionDescription.of("category.gui.hud.description".translate("config")))
                        .option(Option.createBuilder<Boolean>()
                            .name("category.gui.hud.show".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.show.description".translate("config")))
                            .binding(true, { HANDLER.instance().showHud }) { value -> HANDLER.instance().showHud = value }
                            .controller { option -> BooleanControllerBuilder.create(option)
                                .formatValue { value -> "category.gui.hud.show.$value".translate("config") }
                                .coloured(true)}
                            .build())
                        .option(ButtonOption.createBuilder()
                            .name("category.gui.hud.position".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.position.description".translate("config")))
                            .available(HANDLER.instance().showHud)
                            .text("category.gui.hud.position.edit".translate("config"))
                            .action { screen, option ->
                                Minecraft.getInstance().gui.setScreen(HudPositionEditScreen(screen))
                            }
                            .build())
                        .option(Option.createBuilder<String>()
                            .name("category.gui.hud.sprites.left".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.sprites.left.description".translate("config")))
                            .available(HANDLER.instance().showHud)
                            .binding("minecraft:hud/hotbar_offhand_right", { HANDLER.instance().hudSprites.leftHand }) { value -> HANDLER.instance().hudSprites.leftHand = value }
                            .controller(StringControllerBuilder::create)
                            .build())
                        .option(Option.createBuilder<String>()
                            .name("category.gui.hud.sprites.right".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.sprites.right.description".translate("config")))
                            .available(HANDLER.instance().showHud)
                            .binding("minecraft:hud/hotbar_offhand_left", { HANDLER.instance().hudSprites.rightHand }) { value -> HANDLER.instance().hudSprites.rightHand = value }
                            .controller(StringControllerBuilder::create)
                            .build())
                        .option(Option.createBuilder<Boolean>()
                            .name("category.gui.hud.spyglass_overlay".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.spyglass_overlay.description".translate("config")))
                            .binding(true, { HANDLER.instance().spyglassHudOverlay }) { value -> HANDLER.instance().spyglassHudOverlay = value }
                            .controller { option -> BooleanControllerBuilder.create(option)
                                .formatValue { value -> "category.gui.hud.spyglass_overlay.$value".translate("config") }
                                .coloured(true) }
                            .build())
                        .option(Option.createBuilder<String>()
                            .name("category.gui.hud.spyglass_overlay_sprite".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.spyglass_overlay_sprite.description".translate("config")))
                            .available(HANDLER.instance().spyglassHudOverlay)
                            .binding("minecraft:misc/spyglass_scope", { HANDLER.instance().spyglassHudOverlaySprite }) { value -> HANDLER.instance().spyglassHudOverlaySprite = value }
                            .controller(StringControllerBuilder::create)
                            .build())
                        .option(Option.createBuilder<Color>()
                            .name("category.gui.hud.spyglass_overlay_frame".translate("config"))
                            .description(OptionDescription.of("category.gui.hud.spyglass_overlay_frame.description".translate("config")))
                            .available(HANDLER.instance().spyglassHudOverlay)
                            .binding(Color(0, 0, 0, 255), { HANDLER.instance().spyglassHudOverlayFrame }) { value -> HANDLER.instance().spyglassHudOverlayFrame = value }
                            .controller { option -> ColorControllerBuilder.create(option)
                                .allowAlpha(true)}
                            .build())
                        .build())
                    .group(OptionGroup.createBuilder()
                        .name("category.gui.screens".translate("config"))
                        .description(OptionDescription.of("category.gui.screens.description".translate("config")))
                        .option(Option.createBuilder<String>()
                            .name("category.gui.screens.spyglass_empty_sprite".translate("config"))
                            .description(OptionDescription.of("category.gui.screens.spyglass_empty_sprite.description".translate("config")))
                            .binding("spiteful:container/slot/spyglass", { HANDLER.instance().spyglassInventoryEmptySprite }) { value -> HANDLER.instance().spyglassInventoryEmptySprite = value }
                            .controller(StringControllerBuilder::create)
                            .build())
                        .option(ButtonOption.createBuilder()
                            .name("category.gui.screens.position".translate("config"))
                            .description(OptionDescription.of("category.gui.screens.position.description".translate("config")))
                            .text("category.gui.screens.position.edit".translate("config"))
                            .action { screen, option -> Minecraft.getInstance().gui.setScreen(InventoryPositionEditScreen(screen)) }
                            .build())
                        .option(Option.createBuilder<String>()
                            .name("category.gui.screens.spyglass_sprite".translate("config"))
                            .description(OptionDescription.of("category.gui.screens.spyglass_sprite.description".translate("config")))
                            .binding("minecraft:container/slot", { HANDLER.instance().spyglassInventorySprite }) { value -> HANDLER.instance().spyglassInventorySprite = value }
                            .controller(StringControllerBuilder::create)
                            .build())
                        .build())
                    .build())
                .build()
    }

    //<editor-fold desc="[Misc category fields]">
    //<editor-fold desc="[Zoom group fields]">
    @SerialEntry(comment = "The starting value and most zoomed out value (in percentages)")
    var minimumZoom = 20

    @SerialEntry(comment = "The most zoomed in value (in percentages)")
    var maximumZoom = 5

    @SerialEntry(comment = "The amount you zoom with each scroll (in percentages)")
    var zoomStep = 5
    //</editor-fold>
    //</editor-fold>
    //<editor-fold desc="[Gui category fields]">
    //<editor-fold desc="[Hud group fields]">
    @SerialEntry(comment = "Whether to show the spyglass slot's contents like the offhand")
    var showHud = true
    @SerialEntry(comment = "The position offsets of the spyglass slot when it is rendered on the hud")
    var hudPosition = HudSpyglassPosition(Vec2(0.0F, 0.0F), Vec2(0.0F, 0.0F))
    @SerialEntry(comment = "The identifier of the hotbar sprites used by the spyglass slot")
    var hudSprites = HudSprites("minecraft:hud/hotbar_offhand_right", "minecraft:hud/hotbar_offhand_left")
    @SerialEntry(comment = "Whether to show the spyglass overlay when scoping")
    var spyglassHudOverlay = true
    @SerialEntry(comment = "The sprite used by the spyglass scope overlay")
    var spyglassHudOverlaySprite = "minecraft:misc/spyglass_scope"
    @SerialEntry(comment = "The color of the frame surrounding the spyglass scope overlay sprite when scoping")
    var spyglassHudOverlayFrame = Color(0, 0, 0, 255)
    //</editor-fold>
    //<editor-fold desc="[Screens group fields]">
    @SerialEntry(comment = "The sprite overlayed over the spyglass slot in the inventory when it is empty")
    var spyglassInventoryEmptySprite = "spiteful:container/slot/spyglass"
    @SerialEntry(comment = "The position offset of the spyglass slot when it is rendered in the inventory")
    var spyglassInventoryOffset = InventorySpyglassPosition(Vec2(0.0F, 0.0F), Vec2(0.0F, 0.0F))
    @SerialEntry(comment = "The sprite the spyglass slot uses in the inventory")
    var spyglassInventorySprite = "minecraft:container/slot"
    //</editor-fold>
    //</editor-fold>
}