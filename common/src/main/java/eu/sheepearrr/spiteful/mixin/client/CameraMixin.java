package eu.sheepearrr.spiteful.mixin.client;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @ModifyConstant(
            method = "tickFov",
            constant = @Constant(floatValue = 0.1F)
    )
    private float spiteful$unlimitFov(float constant) {
        return Float.MIN_VALUE;
    }
}
