package eu.sheepearrr.spiteful.mixin;

import eu.sheepearrr.spiteful.platform.Services;
import eu.sheepearrr.spiteful.util.SpyglassSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryMenu.class)
public abstract class InventoryMenuMixin extends AbstractCraftingMenu {
    public InventoryMenuMixin(MenuType<?> menuType, int containerId, int width, int height) {
        super(menuType, containerId, width, height);
    }

    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void spiteful$addSpyglassSlot(Inventory inventory, boolean active, Player owner, CallbackInfo ci) {
        this.addSlot(new SpyglassSlot(inventory, 77, 44));
    }
}
