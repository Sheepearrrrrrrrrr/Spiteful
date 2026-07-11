package eu.sheepearrr.spiteful.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import eu.sheepearrr.spiteful.client.CommonClientObject;
import net.minecraft.client.player.AbstractClientPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin {
    @WrapOperation(
            method = "getFieldOfViewModifier",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;isUsingItem()Z")
    )
    private boolean spiteful$OrScopingExclamationMarkExclamationMarkExclamationMark(AbstractClientPlayer instance, Operation<Boolean> original) {
        return original.call(instance) || CommonClientObject.isUsingSpyglass;
    }

    @ModifyConstant(
            method = "getFieldOfViewModifier",
            constant = @Constant(floatValue = 0.1F)
    )
    private float spiteful$scroll(float constant) {
        return CommonClientObject.zoomAmount / 100.0F;
    }
}
