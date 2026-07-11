package eu.sheepearrr.spiteful.client.screen

import eu.sheepearrr.spiteful.CommonObject.translate
import eu.sheepearrr.spiteful.Constants.identifier
import eu.sheepearrr.spiteful.Constants.vanilla
import eu.sheepearrr.spiteful.platform.Services
import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.Tooltip
import net.minecraft.client.gui.screens.Screen
import net.minecraft.client.input.MouseButtonEvent
import net.minecraft.client.renderer.RenderPipelines
import net.minecraft.network.chat.Component
import net.minecraft.network.chat.TextColor
import net.minecraft.resources.Identifier
import net.minecraft.util.CommonColors
import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.phys.Vec2

class HudPositionEditScreen(val parent: Screen?) : Screen("category.gui.hud.position.screen".translate("config")) {
    companion object {
        internal val HOTBAR_SPRITE = "hud/hotbar".vanilla()
        internal fun Vec2.int() : Vec2 = Vec2(this.x.toInt().toFloat(), this.y.toInt().toFloat())
    }

    var selectedArm = this.minecraft.options.mainHand().get().opposite
    var offset = Vec2(0.0F, 0.0F)
    lateinit var resetButton: Button
    lateinit var saveButton: Button

    override fun init() {
        val buttonWidth = 98
        val buttonHeight = 20
        val half = (buttonWidth * 2 + 4) / 2
        this.addRenderableWidget(
            Button.builder("category.gui.hud.position.screen.exit".translate("config").withColor(TextColor.RED))
            { button ->
                this.onClose()
            }.tooltip(Tooltip.create("category.gui.hud.position.screen.exit.tooltip".translate("config"))).bounds(this.width / 2 - half, 8 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.addRenderableWidget(
            Button.builder("category.gui.hud.position.screen.arm".translate("config"))
            { button ->
                this.selectedArm = this.selectedArm.opposite
                this.updateContentBasedOnArm()
            }.tooltip(Tooltip.create("category.gui.hud.position.screen.arm.tooltip".translate("config"))).bounds(this.width / 2 + 2, 8 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.resetButton = this.addRenderableWidget(
            Button.builder("category.gui.hud.position.screen.reset".translate("config").withColor(TextColor.RED))
            { button ->
                this.offset = Services.PLATFORM.getHudPosition(this.selectedArm)
                button.active = false
                this.saveButton.active = false
            }.tooltip(Tooltip.create("category.gui.hud.position.screen.reset.tooltip".translate("config"))).bounds(this.width / 2 - half, buttonHeight + 12 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.saveButton = this.addRenderableWidget(
            Button.builder("category.gui.hud.position.screen.save".translate("config").withColor(TextColor.GREEN))
            { button ->
                Services.PLATFORM.setHudPosition(this.selectedArm, this.offset.int())
                button.active = false
                this.resetButton.active = false
            }.tooltip(Tooltip.create("category.gui.hud.position.screen.save.tooltip".translate("config"))).bounds(this.width / 2 + 2, buttonHeight + 12 + this.font.lineHeight, buttonWidth, buttonHeight).build())
        this.updateContentBasedOnArm()
    }

    fun updateContentBasedOnArm() {
        this.offset = Services.PLATFORM.getHudPosition(this.selectedArm)
        this.resetButton.active = false
        this.saveButton.active = false
    }

    override fun onClose() = this.minecraft.gui.setScreen(this.parent)

    override fun extractRenderState(graphics: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, a: Float) {
        super.extractRenderState(graphics, mouseX, mouseY, a)
        val arm = Component.translatable("category.gui.hud.position.screen.arm.text".identifier().toLanguageKey("config"), this.selectedArm.caption())
        graphics.text(this.font, arm, (this.width - this.font.width(arm)) / 2, 4, CommonColors.WHITE)
        val screenCenter = graphics.guiWidth() / 2
        val halfHotbar = 91
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR_SPRITE, screenCenter - halfHotbar, graphics.guiHeight() - 22, halfHotbar * 2, 22)
        var text: Int
        if (this.selectedArm == HumanoidArm.RIGHT) {
            text = screenCenter - halfHotbar - 29 + this.offset.x.toInt()
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Identifier.parse(Services.PLATFORM.getHudSprites(this.selectedArm)), screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 23 + this.offset.y.toInt(), 29, 24)
            // White
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar - 1 + this.offset.x.toInt(), graphics.guiHeight() - 21 + this.offset.y.toInt(), CommonColors.WHITE)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 1 + this.offset.y.toInt(), screenCenter - halfHotbar - 1 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.WHITE)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 1 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.WHITE)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar - 28 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.WHITE)
            // Yellow
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar - 7 + this.offset.x.toInt(), graphics.guiHeight() - 21 + this.offset.y.toInt(), CommonColors.YELLOW)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 1 + this.offset.y.toInt(), screenCenter - halfHotbar - 7 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.YELLOW)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar - 28 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.YELLOW)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 8 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar - 7 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.YELLOW)
            // Red
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 32 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter - halfHotbar - 25 + this.offset.x.toInt(), graphics.guiHeight() - 21 + this.offset.y.toInt(), CommonColors.RED)
            graphics.fill(RenderPipelines.GUI, screenCenter - halfHotbar - 29 + this.offset.x.toInt(), graphics.guiHeight() - 25 + this.offset.y.toInt(), screenCenter - halfHotbar - 28 + this.offset.x.toInt(), graphics.guiHeight() - 18 + this.offset.y.toInt(), CommonColors.RED)
        } else {
            text = screenCenter + halfHotbar + this.offset.x.toInt()
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Identifier.parse(Services.PLATFORM.getHudSprites(this.selectedArm)), screenCenter + halfHotbar + this.offset.x.toInt(), graphics.guiHeight() - 23 + this.offset.y.toInt(), 29, 24)
            // White
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 29 + this.offset.x.toInt(), graphics.guiHeight() - 21 + this.offset.y.toInt(), CommonColors.WHITE)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + this.offset.x.toInt(), graphics.guiHeight() - 1 + this.offset.y.toInt(), screenCenter + halfHotbar + 29 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.WHITE)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + 28 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 29 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.WHITE)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 1 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.WHITE)
            // Yellow
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + 7 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 29 + this.offset.x.toInt(), graphics.guiHeight() - 21 + this.offset.y.toInt(), CommonColors.YELLOW)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + 7 + this.offset.x.toInt(), graphics.guiHeight() - 1 + this.offset.y.toInt(), screenCenter + halfHotbar + 29 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.YELLOW)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + 8 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 7 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.YELLOW)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + 28 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 29 + this.offset.x.toInt(), graphics.guiHeight() + this.offset.y.toInt(), CommonColors.YELLOW)
            // Red
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar - 3 + this.offset.x.toInt(), graphics.guiHeight() - 22 + this.offset.y.toInt(), screenCenter + halfHotbar + 4 + this.offset.x.toInt(), graphics.guiHeight() - 21 + this.offset.y.toInt(), CommonColors.RED)
            graphics.fill(RenderPipelines.GUI, screenCenter + halfHotbar + this.offset.x.toInt(), graphics.guiHeight() - 25 + this.offset.y.toInt(), screenCenter + halfHotbar + 1 + this.offset.x.toInt(), graphics.guiHeight() - 18 + this.offset.y.toInt(), CommonColors.RED)
        }
        graphics.text(this.font, "${this.offset.x.toInt()}, ${this.offset.y.toInt()}", text, graphics.guiHeight() - 23 - 2 - this.font.lineHeight + this.offset.y.toInt(), CommonColors.WHITE, true)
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
        if (this.selectedArm == HumanoidArm.RIGHT)
            mouseX > this.width / 2 - 91 - 29 - 4 + this.offset.x.toInt() && mouseX < this.width / 2 - 91 + 4 + this.offset.x.toInt() && mouseY > this.height - 23 - 4 + this.offset.y.toInt() && mouseY < this.height + 4 + this.offset.y.toInt()
        else
            mouseX > this.width / 2 + 91 - 4 + this.offset.x.toInt() && mouseX < this.width / 2 + 91 + 29 + 4 + this.offset.x.toInt() && mouseY > this.height - 23 - 4 + this.offset.y.toInt() && mouseY < this.height + 4 + this.offset.y.toInt()
}