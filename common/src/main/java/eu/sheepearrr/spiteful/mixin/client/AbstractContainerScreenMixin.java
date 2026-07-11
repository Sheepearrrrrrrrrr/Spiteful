package eu.sheepearrr.spiteful.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import eu.sheepearrr.spiteful.client.SpitefulKeys;
import eu.sheepearrr.spiteful.networking.ServerboundSwapSpyglassPayload;
import eu.sheepearrr.spiteful.platform.Services;
import eu.sheepearrr.spiteful.util.SlotAttachment;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen {
    @Shadow
    public abstract T getMenu();

    @Shadow
    @Nullable
    protected Slot hoveredSlot;

    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @ModifyReturnValue(
            method = "checkHotbarKeyPressed",
            at = @At("TAIL")
    )
    private boolean spiteful$swapSpyglass(boolean original, @Local(argsOnly = true, name = "event") KeyEvent event) {
        if (this.hoveredSlot != null && this.getMenu().getCarried().isEmpty() && !((SlotAttachment) this.hoveredSlot).spiteful$isSpyglass() && SpitefulKeys.SWAP_SPYGLASS.matches(event)) {
            this.minecraft.getConnection().send(new ServerboundCustomPayloadPacket(new ServerboundSwapSpyglassPayload(this.hoveredSlot.getContainerSlot())));
            return true;
        }
        return original;
    }

    @Inject(
            method = "checkHotbarMouseClicked",
            at = @At("TAIL")
    )
    private void spiteful$swapSpyglassAgainDotDotDot(MouseButtonEvent event, CallbackInfo ci) {
        if (this.hoveredSlot != null && this.getMenu().getCarried().isEmpty() && !((SlotAttachment) this.hoveredSlot).spiteful$isSpyglass() && SpitefulKeys.SWAP_SPYGLASS.matchesMouse(event))
            this.minecraft.getConnection().send(new ServerboundCustomPayloadPacket(new ServerboundSwapSpyglassPayload(this.hoveredSlot.getContainerSlot())));
    }

    @WrapOperation(
            method = "extractSlot",
            at = @At(value = "FIELD", target = "Lnet/minecraft/world/inventory/Slot;x:I", opcode = Opcodes.GETFIELD)
    )
    private int spiteful$offsetSpyglassX(Slot instance, Operation<Integer> original) {
        return original.call(instance) + (((SlotAttachment) instance).spiteful$isSpyglass() ? (int) Services.PLATFORM.getSpyglassInventoryOffset(false).x : 0);
    }

    @WrapOperation(
            method = "extractSlot",
            at = @At(value = "FIELD", target = "Lnet/minecraft/world/inventory/Slot;y:I", opcode = Opcodes.GETFIELD)
    )
    private int spiteful$offsetSpyglassY(Slot instance, Operation<Integer> original) {
        return original.call(instance) + (((SlotAttachment) instance).spiteful$isSpyglass() ? (int) Services.PLATFORM.getSpyglassInventoryOffset(false).y : 0);
    }

    @ModifyArgs(
            method = "isHovering(Lnet/minecraft/world/inventory/Slot;DD)Z",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;isHovering(IIIIDD)Z")
    )
    private void spiteful$hoverInTheRightPlace(Args args, @Local(argsOnly = true, name = "slot") Slot slot) {
        if (!((SlotAttachment) slot).spiteful$isSpyglass())
            return;
        args.set(0, ((int) args.get(0)) + (int) Services.PLATFORM.getSpyglassInventoryOffset(false).x);
        args.set(1, ((int) args.get(1)) + (int) Services.PLATFORM.getSpyglassInventoryOffset(false).y);
    }

    @ModifyArgs(
            method = "extractSlotHighlightBack",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V")
    )
    private void spiteful$backHighlightInTheRightPlace(Args args) {
        if (!((SlotAttachment) this.hoveredSlot).spiteful$isSpyglass())
            return;
        args.set(2, ((int) args.get(2)) + (int) Services.PLATFORM.getSpyglassInventoryOffset(false).x);
        args.set(3, ((int) args.get(3)) + (int) Services.PLATFORM.getSpyglassInventoryOffset(false).y);
    }

    @ModifyArgs(
            method = "extractSlotHighlightFront",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V")
    )
    private void spiteful$frontHighlightInTheRightPlace(Args args) {
        if (!((SlotAttachment) this.hoveredSlot).spiteful$isSpyglass())
            return;
        args.set(2, ((int) args.get(2)) + (int) Services.PLATFORM.getSpyglassInventoryOffset(false).x);
        args.set(3, ((int) args.get(3)) + (int) Services.PLATFORM.getSpyglassInventoryOffset(false).y);
    }
}
