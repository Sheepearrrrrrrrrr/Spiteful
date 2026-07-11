package eu.sheepearrr.spiteful.platform.services

import net.minecraft.world.entity.HumanoidArm
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.Vec2

interface PlatformHelper {
    fun getPlatformName() : String
    fun isModLoaded(id: String) : Boolean
    fun isDevelopmentEnvironment() : Boolean
    fun getEnvironmentName() : String = if (isDevelopmentEnvironment()) "development" else "production"
    fun getSpyglassSlot(player: Player) : ItemStack
    fun setSpyglassSlot(player: Player, stack: ItemStack)
    fun isUsingSpyglass(player: Player) : Boolean
    fun setUsingSpyglass(player: Player, value: Boolean)

    // Config values
    fun getMinimumZoom() : Int
    fun getMaximumZoom() : Int
    fun getZoomStep() : Int
    fun getShowHud() : Boolean
    fun getHudPosition(arm: HumanoidArm) : Vec2
    fun setHudPosition(arm: HumanoidArm, position: Vec2)
    fun getShowSpyglassOverlay() : Boolean
    fun getHudSprites(arm: HumanoidArm) : String
    fun getSpyglassOverlaySprite() : String
    fun getSpyglassOverlayFrame() : Int
    fun getSpyglassInventoryEmptySprite() : String
    fun getSpyglassInventoryOffset(creative: Boolean) : Vec2
    fun setSpyglassInventoryOffset(creative: Boolean, offset: Vec2)
    fun getSpyglassInventorySprite() : String
}