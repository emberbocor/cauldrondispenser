package io.github.emberbocor.cauldrondispenser.mixin;

import java.util.ArrayList;
import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import io.github.emberbocor.cauldrondispenser.cauldron.CauldronDispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.level.block.DispenserBlock;

// Priority above the default 1000: this handler runs last, so the cauldron ends up ahead of behaviors other mods add.
@Mixin(value = DispenserBlock.class, priority = 1100)
public abstract class DispenserBlockMixin {
    // @ModifyArg handlers chain: each mod gets the list the previous one returned, and none can skip the others.
    @ModifyArg(method = "dispenseFrom", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/core/dispenser/DispenseBehavior;dispense(Ljava/lang/Iterable;Lnet/minecraft/core/dispenser/BlockSource;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/world/item/ItemStack;"))
    private Iterable<DispenseBehavior> cauldrondispenser$cauldronFirst(Iterable<DispenseBehavior> behaviors) {
        List<DispenseBehavior> ordered = new ArrayList<>();
        ordered.add(CauldronDispenseBehavior.INSTANCE);
        behaviors.forEach(ordered::add);
        return ordered;
    }
}
