package eu.sheepearrr.spiteful.client.screen

import eu.sheepearrr.spiteful.CommonObject.translate
import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.Constants.vanilla
import eu.sheepearrr.spiteful.platform.Services
import eu.sheepearrr.spiteful.util.SpyglassSlot
import eu.sheepearrr.spiteful.client.screen.HudPositionEditScreen.Companion.int
import eu.sheepearrr.spiteful.mixin.accessor.InventoryMenuAccessor
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.Tooltip
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.gui.screens.inventory.InventoryScreen
import net.minecraft.client.input.MouseButtonEvent
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor
import net.minecraft.util.CommonColors
import net.minecraft.world.inventory.InventoryMenu
import net.minecraft.world.phys.Vec2
import kotlin.properties.Delegates

class InventoryPositionEditScreen(val parent: Screen?) : Screen("category.gui.screens.position.screen".translate("config")) {
    companion object {
        val INVENTORY_LOCATION = "textures/gui/container/inventory.png".vanilla()
        val CREATIVE_INVENTORY_LOCATION = "textures/gui/container/creative_inventory/tab_inventory.png".vanilla()
    }

    var creative = false
    var offset = Vec2(0.0F, 0.0F)
    var imageWidth = 176
    var imageHeight = 166
    var leftPos by Delegates.notNull<Int>()
    var topPos by Delegates.notNull<Int>()
    lateinit var resetButton: Button
    lateinit var saveButton: Button

    override fun init() {
        val buttonWidth = 98
        val buttonHeight = 20
        val half = (buttonWidth * 2 + 4) / 2
        this.addRenderableWidget(
            Button.builder("category.gui.screens.position.screen.exit".translate("config").withColor(TextColor.RED))
            { button ->
                this.onClose()
            }.tooltip(Tooltip.create("category.gui.screens.position.screen.exit.tooltip".translate("config"))).bounds(this.width / 2 - half, 8 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.addRenderableWidget(
            Button.builder("category.gui.screens.position.screen.gamemode".translate("config"))
            { button ->
                this.creative = !this.creative
                this.updateBasedOnGamemode()
            }.tooltip(Tooltip.create("category.gui.screens.position.screen.gamemode.tooltip".translate("config"))).bounds(this.width / 2 + 2, 8 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.resetButton = this.addRenderableWidget(
            Button.builder("category.gui.screens.position.screen.reset".translate("config").withColor(TextColor.RED))
            { button ->
                this.updateBasedOnGamemode()
            }.tooltip(Tooltip.create("category.gui.screens.position.screen.reset.tooltip".translate("config"))).bounds(this.width / 2 - half, buttonHeight + 12 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.saveButton = this.addRenderableWidget(
            Button.builder("category.gui.screens.position.screen.save".translate("config").withColor(TextColor.GREEN))
            { button ->
                Services.PLATFORM.setSpyglassInventoryOffset(this.creative, this.offset.int())
                button.active = false
                this.resetButton.active = false
            }.tooltip(Tooltip.create("category.gui.screens.position.screen.save.tooltip".translate("config"))).bounds(this.width / 2 + 2, buttonHeight + 12 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.updateBasedOnGamemode()
    }

    fun updateBasedOnGamemode() {
        this.offset = Services.PLATFORM.getSpyglassInventoryOffset(this.creative)
        this.resetButton.active = false
        this.saveButton.active = false
        this.imageWidth = if (this.creative) 195 else 176
        this.imageHeight = if (this.creative) 136 else 166
        this.leftPos = (this.width - imageWidth) / 2
        this.topPos = (this.height - imageHeight) / 2
    }

    override fun onClose() = this.minecraft.gui.setScreen(this.parent)

    override fun extractBackground(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, a: Float) {
        super.extractBackground(graphics, mouseX, mouseY, a)
        graphics.blit(RenderPipelines.GUI_TEXTURED, if (this.creative) CREATIVE_INVENTORY_LOCATION else INVENTORY_LOCATION, this.leftPos, this.topPos, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256)
        this.minecraft.player?.let { player ->
            InventoryScreen.extractEntityInInventoryFollowsMouse(graphics, this.leftPos + (if (this.creative) 73 else 26), this.topPos + (if (this.creative) 6 else 8), this.leftPos + (if (this.creative) 105 else 75), this.topPos + (if (this.creative) 49 else 78), if (this.creative) 20 else 30, 0.0625F, mouseX.toFloat(), mouseY.toFloat(), player)
        }
    }

    override fun extractRenderState(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, a: Float) {
        super.extractRenderState(graphics, mouseX, mouseY, a)
        val gamemode = Component.translatable("category.gui.screens.position.screen.gamemode.text".identifier().toLanguageKey("config"),
            Component.translatable(if (this.creative) "gameMode.creative" else "gameMode.survival"))
        graphics.text(this.font, gamemode, (this.width - this.font.width(gamemode)) / 2, 4, CommonColors.WHITE)
        for (i in 0..<4) {
            val sprite = InventoryMenuAccessor.getTextureEmptySlots()[InventoryMenuAccessor.getSlotIds()[i]]!!
            if (this.creative)
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, this.leftPos + 54 + i / 2 * 54, this.topPos + 6 + i % 2 * 27, 16, 16, CommonColors.WHITE)
            else
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, this.leftPos + 8, this.topPos + 8 + i * 18, 16, 16, CommonColors.WHITE)
        }
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, InventoryMenu.EMPTY_ARMOR_SLOT_SHIELD, this.leftPos + (if (this.creative) 35 else 77), this.topPos + (if (this.creative) 20 else 62), 16, 16, CommonColors.WHITE)
        val slotX = this.leftPos + (if (this.creative) 126 else 76) + this.offset.x.toInt()
        val slotY = this.topPos + (if (this.creative) 19 else 43) + this.offset.y.toInt()
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SpyglassSlot.getSlotSprite(), slotX, slotY, 18, 18)
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SpyglassSlot.getEmptySprite(), slotX + 1, slotY + 1, 16, 16)
        // Yellow
        graphics.fill(RenderPipelines.GUI, slotX, slotY, slotX + 18, slotY + 1, CommonColors.YELLOW)
        graphics.fill(RenderPipelines.GUI, slotX, slotY + 17, slotX + 18, slotY + 18, CommonColors.YELLOW)
        graphics.fill(RenderPipelines.GUI, slotX, slotY, slotX + 1, slotY + 18, CommonColors.YELLOW)
        graphics.fill(RenderPipelines.GUI, slotX + 17, slotY, slotX + 18, slotY + 18, CommonColors.YELLOW)
        // Red
        graphics.fill(RenderPipelines.GUI, slotX - 3, slotY, slotX + 4, slotY + 1, CommonColors.RED)
        graphics.fill(RenderPipelines.GUI, slotX, slotY - 3, slotX + 1, slotY + 4, CommonColors.RED)
        // Text
        graphics.text(this.font, "${this.offset.x.toInt()}, ${this.offset.y.toInt()}", slotX, slotY - this.font.lineHeight - 2, CommonColors.WHITE, true)
    }

    override fun mouseDragged(event: MouseButtonEvent, dx: Double, dy: Double): Boolean {
        if (super.mouseDragged(event, dx, dy))
            return true
        if (isOverSprite(event.x, event.y)) {
            this.offset = Vec2(this.offset.x + dx.toFloat(), this.offset.y + dy.toFloat())
            this.resetButton.active = true
            this.saveButton.active = true
            return true
        }
        return false
    }

    fun isOverSprite(mouseX: Double, mouseY: Double) : Boolean =
        mouseX > this.leftPos + (if (this.creative) 126 else 76) + this.offset.x - 4 && mouseX < this.leftPos + (if (this.creative) 126 else 76) + this.offset.x + 18 + 4 && mouseY > this.topPos + (if (this.creative) 19 else 43) + this.offset.y - 4 && mouseY < this.topPos + (if (this.creative) 19 else 43) + this.offset.y + 18 + 4
}