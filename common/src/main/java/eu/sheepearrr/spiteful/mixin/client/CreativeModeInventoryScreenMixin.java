package eu.sheepearrr.spiteful.mixin.client;

import eu.sheepearrr.spiteful.platform.Services;
import eu.sheepearrr.spiteful.util.SlotAttachment;
import eu.sheepearrr.spiteful.util.SpyglassSlot;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class CreativeModeInventoryScreenMixin extends AbstractContainerScreen<CreativeModeInventoryScreen.ItemPickerMenu> {
    public CreativeModeInventoryScreenMixin(CreativeModeInventoryScreen.ItemPickerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @ModifyArgs(
            method = "selectTab",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen$SlotWrapper;<init>(Lnet/minecraft/world/inventory/Slot;III)V")
    )
    private void spiteful$modifyCreation(Args args) {
        final var offset = Services.PLATFORM.getSpyglassInventoryOffset(true);
        if (((SlotAttachment) args.get(0)).spiteful$isSpyglass()) {
            args.set(2, 127 + (int) offset.x);
            args.set(3, 20 + (int) offset.y);
        }
    }

    @Inject(
            method = "extractBackground",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/InventoryScreen;extractEntityInInventoryFollowsMouse(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIIIIFFFLnet/minecraft/world/entity/LivingEntity;)V")
    )
    private void spiteful$drawSlot(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        final var offset = Services.PLATFORM.getSpyglassInventoryOffset(true);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SpyglassSlot.getSlotSprite(), this.leftPos + 126 + (int) offset.x, this.topPos + 19 + (int) offset.y, 18, 18);
    }
}
