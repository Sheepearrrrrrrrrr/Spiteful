package eu.sheepearrr.spiteful.mixin;

import eu.sheepearrr.spiteful.util.SlotAttachment;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Slot.class)
public abstract class SlotMixin implements SlotAttachment {
    @Override
    public boolean spiteful$isSpyglass() {
        return false;
    }
}
