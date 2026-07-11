package eu.sheepearrr.spiteful.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import eu.sheepearrr.spiteful.platform.Services;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Hud.class)
public abstract class HudMixin {

    @Shadow
    protected abstract void extractSlot(GuiGraphicsExtractor graphics, int x, int y, DeltaTracker deltaTracker, Player player, ItemStack itemStack, int seed);

    @Inject(
            method = "extractItemHotbar",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1)
    )
    private void spiteful$extractSpyglass(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo ci, @Local(name = "offhandArm") HumanoidArm offhandArm, @Local(name = "screenCenter") int screenCenter, @Local(name = "halfHotbar") int halfHotbar, @Local(name = "player") Player player) {
        var spyglass = Services.PLATFORM.getSpyglassSlot(player);
        if (spyglass.isEmpty() || !Services.PLATFORM.getShowHud())
            return;

        var offset = Services.PLATFORM.getHudPosition(offhandArm);
        if (offhandArm == HumanoidArm.RIGHT) {
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Identifier.parse(Services.PLATFORM.getHudSprites(offhandArm)), screenCenter - halfHotbar - 29 + (int) offset.x, graphics.guiHeight() - 23 + (int) offset.y, 29, 24);
            this.extractSlot(graphics, screenCenter - halfHotbar - 26 + (int) offset.x, graphics.guiHeight() - 19 + (int) offset.y, deltaTracker, player, spyglass, 4);
        } else {
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Identifier.parse(Services.PLATFORM.getHudSprites(offhandArm)), screenCenter + halfHotbar, graphics.guiHeight() - 23, 29, 24);
            this.extractSlot(graphics, screenCenter + halfHotbar + 10 + (int) offset.x, graphics.guiHeight() - 19 + (int) offset.y, deltaTracker, player, spyglass, 4);
        }
    }

    @ModifyArgs(
            method = "extractItemHotbar",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blitSprite(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V", ordinal = 1)
    )
    private void spiteful$whosThatPokemonQuestionMarkItsSpyglassExclamationMark(Args args, @Local(name = "graphics", argsOnly = true) GuiGraphicsExtractor graphics, @Local(name = "offhandArm") HumanoidArm offhandArm, @Local(name = "screenCenter") int screenCenter, @Local(name = "halfHotbar") int halfHotbar, @Local(name = "player") Player player) {
        if (!Services.PLATFORM.isUsingSpyglass(player) || !Services.PLATFORM.getShowHud())
            return;

        var offset = Services.PLATFORM.getHudPosition(offhandArm);
        if (offhandArm == HumanoidArm.RIGHT) {
            args.set(2, screenCenter - halfHotbar - 30 + (int) offset.x);
            args.set(3, graphics.guiHeight() - 23 + (int) offset.y);
        } else {
            args.set(2, screenCenter + halfHotbar + 6 + (int) offset.x);
            args.set(3, graphics.guiHeight() - 23 + (int) offset.y);
        }
    }

    @Inject(
            method = "extractSpyglassOverlay",
            at = @At("HEAD"),
            cancellable = true
    )
    private void spiteful$removeOverlayIfNeeded(GuiGraphicsExtractor graphics, float scale, CallbackInfo ci) {
        if (!Services.PLATFORM.getShowSpyglassOverlay())
            ci.cancel();
    }

    @ModifyArg(
            method = "extractSpyglassOverlay",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;blit(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIFFIIII)V"),
            index = 1
    )
    private Identifier spiteful$modifyOverlaySprite(Identifier texture) {
        return Identifier.parse(Services.PLATFORM.getSpyglassOverlaySprite()).withPrefix("textures/").withSuffix(".png");
    }

    @ModifyConstant(
            method = "extractSpyglassOverlay",
            constant = @Constant(intValue = -16777216)
    )
    private int spiteful$modifyOverlayFrame(int constant) {
        return Services.PLATFORM.getSpyglassOverlayFrame();
    }
}
