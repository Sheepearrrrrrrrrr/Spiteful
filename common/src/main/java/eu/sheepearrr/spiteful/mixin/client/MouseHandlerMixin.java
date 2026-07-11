package eu.sheepearrr.spiteful.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import eu.sheepearrr.spiteful.client.CommonClientObject;
import eu.sheepearrr.spiteful.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @WrapOperation(
            method = "onScroll",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V")
    )
    private void spiteful$zoomWithSpyglass(Inventory instance, int selected, Operation<Void> original, @Local(name = "wheel") int wheel) {
        if (Services.PLATFORM.isUsingSpyglass(instance.player)) {
            var step = (int) -Math.signum((double) wheel) * Services.PLATFORM.getZoomStep();
            CommonClientObject.zoomAmount = Mth.clamp(CommonClientObject.zoomAmount + step, Services.PLATFORM.getMaximumZoom(), Services.PLATFORM.getMinimumZoom());
            this.minecraft.gui.chatListener().handleOverlay(Component.literal("Zoom: ").append(Component.literal(CommonClientObject.zoomAmount + "%").withColor(TextColor.GREEN)));
            return;
        }
        original.call(instance, selected);
    }
}
