package eu.sheepearrr.spiteful.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import eu.sheepearrr.spiteful.platform.Services;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar implements ContainerUser {
    protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @ModifyReturnValue(
            method = "isScoping",
            at = @At("RETURN")
    )
    private boolean spiteful$orIsScopingInWithSlot(boolean original) {
        return original || Services.PLATFORM.isUsingSpyglass((Player) (Object) this);
    }
}
