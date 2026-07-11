package eu.sheepearrr.spiteful.util

import eu.sheepearrr.spiteful.SpitefulTags
import eu.sheepearrr.spiteful.platform.Services
import net.minecraft.resources.Identifier
import net.minecraft.world.Container
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.inventory.Slot
import net.minecraft.world.item.ItemStack

class SpyglassSlot(container: Container, x: Int, y: Int) : Slot(container, container.containerSize, x, y), SlotAttachment {
    companion object {
        @JvmStatic
        fun getSlotSprite() : Identifier = Identifier.parse(Services.PLATFORM.getSpyglassInventorySprite())
        @JvmStatic
        fun getEmptySprite() : Identifier = Identifier.parse(Services.PLATFORM.getSpyglassInventoryEmptySprite())
    }

    override fun getItem(): ItemStack {
        if (container is Inventory) {
            val stack = Services.PLATFORM.getSpyglassSlot((this.container as Inventory).player)
            return stack
        }
        return ItemStack.EMPTY
    }
    override fun mayPlace(stack: ItemStack) : Boolean = stack.`is`(SpitefulTags.SPYGLASSES)
    override fun remove(amount: Int) : ItemStack = if (!this.item.isEmpty && amount > 0) this.item.split(amount) else ItemStack.EMPTY
    override fun getNoItemIcon() : Identifier = getEmptySprite()
    override fun `spiteful$isSpyglass`() : Boolean = true
    override fun set(stack: ItemStack) {
        if (this.container is Inventory)
            Services.PLATFORM.setSpyglassSlot((this.container as Inventory).player, stack)
        this.setChanged()
    }
}