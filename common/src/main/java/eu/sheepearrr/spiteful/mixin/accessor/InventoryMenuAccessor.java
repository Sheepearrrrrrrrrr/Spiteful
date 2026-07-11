package eu.sheepearrr.spiteful.mixin.accessor;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import org.apache.commons.lang3.NotImplementedException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(InventoryMenu.class)
public interface InventoryMenuAccessor {
    @Accessor(value = "SLOT_IDS")
    static EquipmentSlot[] getSlotIds() {
        throw new NotImplementedException("InventoryMenuAccessor mixin failed to apply");
    }

    @Accessor(value = "TEXTURE_EMPTY_SLOTS")
    static Map<EquipmentSlot, Identifier> getTextureEmptySlots() {
        throw new NotImplementedException("InventoryMenuAccessor mixin failed to apply");
    }
    @Accessor(value = "owner")
    Player spiteful$getOwner();
}
