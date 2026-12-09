package darkorg.betterpunching.common.util;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

import java.util.Set;

public final class HotChecks {
    public static boolean isHot(BlockState pState) {
        return parseHotBlocks().contains(pState.getBlock());
    }

    public static boolean isHot(FluidState pState) {
        if (pState.is(Fluids.EMPTY)) {
            return false;
        }
        return parseHotFluids().contains(pState.getType());
    }

    public static Set<Block> parseHotBlocks() {
        return ConfigLists.parseConfig(BetterPunchingConfig.BLOCK_CHECKS.hotBlocks, BuiltInRegistries.BLOCK);
    }

    public static Set<Fluid> parseHotFluids() {
        return ConfigLists.parseConfig(BetterPunchingConfig.BLOCK_CHECKS.hotFluids, BuiltInRegistries.FLUID);
    }
}
