package eu.sheepearrr.spiteful.mixin.client;

import eu.sheepearrr.spiteful.client.SpitefulKeys;
import eu.sheepearrr.spiteful.networking.ServerboundSwapSpyglassPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.ServerboundCustomPayloadPacket;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Shadow
    @Nullable
    public LocalPlayer player;

    @Shadow
    public abstract @Nullable ClientPacketListener getConnection();

    @Inject(
            method = "handleKeybinds",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Gui;handleKeybinds()V")
    )
    private void spiteful$handleKeybinds(CallbackInfo ci) {
        while (SpitefulKeys.SWAP_SPYGLASS.consumeClick())
            if (!this.player.isSpectator())
                this.getConnection().send(new ServerboundCustomPayloadPacket(new ServerboundSwapSpyglassPayload(this.player.getInventory().getSelectedSlot())));
    }
}
