package darkorg.betterpunching.common.util;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.registry.BetterPunchingTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.piston.MovingPistonBlock;
import net.minecraft.world.level.block.piston.PistonHeadBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Block classification using tags and configuration lists.
 */
public final class BlockChecks {
    public static boolean isTechnicallyExcluded(BlockState pState) {
        return isTechnicallyExcluded(pState.getBlock());
    }

    public static boolean isTechnicallyExcluded(Block pBlock) {
        return pBlock.defaultDestroyTime() <= 0.0F || pBlock instanceof LiquidBlock || pBlock instanceof PistonHeadBlock || pBlock instanceof MovingPistonBlock;
    }

    public static boolean isWood(BlockState pState) {
        return (pState.is(BetterPunchingTags.Blocks.WOOD) || ConfigLists.matches(BetterPunchingConfig.BLOCK_CHECKS.woodWhitelist, pState))
                && !ConfigLists.matches(BetterPunchingConfig.BLOCK_CHECKS.woodBlacklist, pState);
    }

    public static boolean isCactus(BlockState pState) {
        return (pState.is(BetterPunchingTags.Blocks.CACTUS) || pState.getBlock() instanceof CactusBlock || ConfigLists.matches(BetterPunchingConfig.BLOCK_CHECKS.cactusWhitelist, pState))
                && !ConfigLists.matches(BetterPunchingConfig.BLOCK_CHECKS.cactusBlacklist, pState);
    }

    public static boolean isGlass(BlockState pState) {
        return (
                pState.is(BetterPunchingTags.Blocks.GLASS) || pState.is(Blocks.GLASS_PANE) || pState.is(Blocks.TINTED_GLASS) ||
                pState.getBlock() instanceof StainedGlassPaneBlock || pState.getBlock() instanceof StainedGlassBlock ||
                ConfigLists.matches(BetterPunchingConfig.BLOCK_CHECKS.glassWhitelist, pState)
        )
                &&
                !ConfigLists.matches(BetterPunchingConfig.BLOCK_CHECKS.glassBlacklist, pState);
    }
}
