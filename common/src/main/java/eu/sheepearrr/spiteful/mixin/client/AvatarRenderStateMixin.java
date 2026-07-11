package eu.sheepearrr.spiteful.mixin.client;

import eu.sheepearrr.spiteful.util.AvatarStateAttachment;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.Avatar;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AvatarRenderState.class)
public abstract class AvatarRenderStateMixin extends HumanoidRenderState implements AvatarStateAttachment {
    @Unique
    private Avatar spiteful$entity;

    @Override
    public @NotNull Avatar spiteful$getEntity() {
        return this.spiteful$entity;
    }

    @Override
    public void spiteful$setEntity(@NotNull Avatar entity) {
        this.spiteful$entity = entity;
    }
}
