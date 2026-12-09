package darkorg.betterpunching.common.util;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.registry.BetterPunchingTags;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Correct-tool rules.
 * Config wins over tags; {@code hasNoCorrectTool} wins over {@code requiresCorrectTool}.
 */
public final class ToolChecks {
    /**
     * Config/tag override, or {@code null} when vanilla should decide.
     * Never call {@code requiresCorrectToolForDrops()} here: this method is used from its mixin.
     */
    public static Boolean getOverride(BlockState pState) {
        if (ConfigLists.matches(BetterPunchingConfig.TOOL_OVERRIDES.hasNoCorrectTool, pState)) {
            return Boolean.FALSE;
        }
        if (ConfigLists.matches(BetterPunchingConfig.TOOL_OVERRIDES.requiresCorrectTool, pState)) {
            return Boolean.TRUE;
        }
        if (pState.is(BetterPunchingTags.Blocks.HAS_NO_CORRECT_TOOL)) {
            return Boolean.FALSE;
        }
        if (pState.is(BetterPunchingTags.Blocks.REQUIRES_CORRECT_TOOL)) {
            return Boolean.TRUE;
        }
        return null;
    }

    public static boolean requiresCorrectTool(BlockState pState) {
        Boolean override = getOverride(pState);
        return override != null ? override : pState.requiresCorrectToolForDrops();
    }
}
