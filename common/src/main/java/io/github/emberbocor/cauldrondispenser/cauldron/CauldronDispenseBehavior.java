package io.github.emberbocor.cauldrondispenser.cauldron;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.world.item.ItemStack;

/** Tried before the item's own behaviors. Never registered, so it is not saved or sent to clients. */
public final class CauldronDispenseBehavior implements DispenseBehavior {
    public static final CauldronDispenseBehavior INSTANCE = new CauldronDispenseBehavior();
    private static final MapCodec<CauldronDispenseBehavior> CODEC = MapCodec.unit(INSTANCE);

    private CauldronDispenseBehavior() {
    }

    @Override
    public DispenseResult execute(BlockSource source, ItemStack stack) {
        ItemStack result = CauldronDispensing.interact(source, stack);
        return result == null ? DispenseResult.failure() : DispenseBehavior.consumeWithRemainder(source, stack, result);
    }

    @Override
    public MapCodec<CauldronDispenseBehavior> codec() {
        return CODEC;
    }
}
