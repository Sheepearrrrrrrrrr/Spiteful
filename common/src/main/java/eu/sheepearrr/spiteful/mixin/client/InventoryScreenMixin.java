package eu.sheepearrr.spiteful.mixin.client;

import eu.sheepearrr.spiteful.mixin.accessor.InventoryMenuAccessor;
import eu.sheepearrr.spiteful.platform.Services;
import eu.sheepearrr.spiteful.util.SlotAttachment;
import eu.sheepearrr.spiteful.util.SpyglassSlot;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends AbstractRecipeBookScreen<InventoryMenu> {
    public InventoryScreenMixin(InventoryMenu menu, RecipeBookComponent<?> recipeBookComponent, Inventory inventory, Component title) {
        super(menu, recipeBookComponent, inventory, title);
    }

    @Inject(
            method = "extractBackground",
            at = @At("TAIL")
    )
    private void spiteful$drawSlot(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a, CallbackInfo ci) {
        final var offset = Services.PLATFORM.getSpyglassInventoryOffset(false);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, SpyglassSlot.getSlotSprite(), this.leftPos + 76 + (int) offset.x, this.topPos + 43 + (int) offset.y, 18, 18);
    }
}
