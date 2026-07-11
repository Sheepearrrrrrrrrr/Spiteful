package eu.sheepearrr.spiteful.platform

import eu.sheepearrr.spiteful.SpitefulAttachments
import eu.sheepearrr.spiteful.client.SpitefulConfig
import eu.sheepearrr.spiteful.platform.services.PlatformHelper
import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.Vec2
import net.neoforged.fml.ModList
import net.neoforged.fml.loading.FMLLoader

class NeoForgePlatformHelper : PlatformHelper {
    override fun getPlatformName(): String = "NeoForge"
    override fun isModLoaded(id: String): Boolean = ModList.get().isLoaded(id)
    override fun isDevelopmentEnvironment(): Boolean = !FMLLoader.getCurrent().isProduction
    override fun getSpyglassSlot(player: Player): ItemStack = player.getData(SpitefulAttachments.SPYGLASS_SLOT)
    override fun isUsingSpyglass(player: Player): Boolean = player.getData(SpitefulAttachments.USING_SPYGLASS)
    override fun setSpyglassSlot(player: Player, stack: ItemStack) {
        player.setData(SpitefulAttachments.SPYGLASS_SLOT, stack)
    }

    override fun setUsingSpyglass(player: Player, value: Boolean) {
        player.setData(SpitefulAttachments.USING_SPYGLASS, value)
    }

    // Config values
    override fun getMinimumZoom() : Int = SpitefulConfig.HANDLER.instance().minimumZoom
    override fun getMaximumZoom() : Int = SpitefulConfig.HANDLER.instance().maximumZoom
    override fun getZoomStep() : Int = SpitefulConfig.HANDLER.instance().zoomStep
    override fun getShowHud() : Boolean = SpitefulConfig.HANDLER.instance().showHud
    override fun getHudPosition(arm: HumanoidArm) : Vec2 =
        if (arm == HumanoidArm.RIGHT)
            SpitefulConfig.HANDLER.instance().hudPosition.rightHand
        else
            SpitefulConfig.HANDLER.instance().hudPosition.leftHand

    override fun setHudPosition(arm: HumanoidArm, position: Vec2) {
        if (arm == HumanoidArm.RIGHT)
            SpitefulConfig.HANDLER.instance().hudPosition.rightHand = position
        else
            SpitefulConfig.HANDLER.instance().hudPosition.leftHand = position
    }

    override fun getShowSpyglassOverlay(): Boolean = SpitefulConfig.HANDLER.instance().spyglassHudOverlay
    override fun getHudSprites(arm: HumanoidArm) : String =
        if (arm == HumanoidArm.RIGHT)
            SpitefulConfig.HANDLER.instance().hudSprites.rightHand
        else
            SpitefulConfig.HANDLER.instance().hudSprites.leftHand

    override fun getSpyglassOverlaySprite() : String = SpitefulConfig.HANDLER.instance().spyglassHudOverlaySprite
    override fun getSpyglassOverlayFrame() : Int = SpitefulConfig.HANDLER.instance().spyglassHudOverlayFrame.rgb
    override fun getSpyglassInventoryEmptySprite() : String = SpitefulConfig.HANDLER.instance().spyglassInventoryEmptySprite
    override fun getSpyglassInventoryOffset(creative: Boolean) : Vec2 =
        if (creative)
            SpitefulConfig.HANDLER.instance().spyglassInventoryOffset.creative
        else
            SpitefulConfig.HANDLER.instance().spyglassInventoryOffset.survival

    override fun setSpyglassInventoryOffset(creative: Boolean, offset: Vec2) {
        if (creative)
            SpitefulConfig.HANDLER.instance().spyglassInventoryOffset.creative = offset
        else
            SpitefulConfig.HANDLER.instance().spyglassInventoryOffset.survival = offset
    }

    override fun getSpyglassInventorySprite() : String = SpitefulConfig.HANDLER.instance().spyglassInventorySprite
}