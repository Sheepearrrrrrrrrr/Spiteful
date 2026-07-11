package eu.sheepearrr.spiteful.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import eu.sheepearrr.spiteful.platform.Services;
import eu.sheepearrr.spiteful.util.AvatarStateAttachment;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AvatarRenderer.class)
public abstract class AvatarRendererMixin<AvatarlikeEntity extends Avatar & ClientAvatarEntity> extends LivingEntityRenderer<AvatarlikeEntity, AvatarRenderState, PlayerModel> {
    public AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadow) {
        super(context, model, shadow);
    }

    @ModifyReturnValue(
            method = "getArmPose(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/world/entity/HumanoidArm;)Lnet/minecraft/client/model/HumanoidModel$ArmPose;",
            at = @At(value = "RETURN")
    )
    private static HumanoidModel.ArmPose spiteful$spyingMyGlass(HumanoidModel.ArmPose original, @Local(argsOnly = true, name = "avatar") final Avatar avatar, @Local(argsOnly = true, name = "arm") final HumanoidArm arm) {
        if (avatar instanceof Player player && Services.PLATFORM.isUsingSpyglass(player) && avatar.getMainArm() == arm)
            return HumanoidModel.ArmPose.SPYGLASS;
        return original;
    }

    @Inject(
            method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
            at = @At("TAIL")
    )
    private void spiteful$updateHeldOnHead(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
        ((AvatarStateAttachment) state).spiteful$setEntity(entity);
        if (entity instanceof Player player && Services.PLATFORM.isUsingSpyglass(player))
            this.itemModelResolver.updateForLiving(state.heldOnHead, Services.PLATFORM.getSpyglassSlot(player), ItemDisplayContext.HEAD, entity);
    }
}
