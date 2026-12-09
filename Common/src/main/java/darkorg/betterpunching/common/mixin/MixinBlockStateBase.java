package darkorg.betterpunching.common.mixin;

import darkorg.betterpunching.common.util.ToolChecks;
import net.minecraft.world.level.block.state.BlockBehaviour.BlockStateBase;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockStateBase.class)
public abstract class MixinBlockStateBase {
    /**
     * Applies the config/tag override only when one exists; otherwise vanilla is kept.
     * Never calls the target method here.
     */
    @Inject(method = "requiresCorrectToolForDrops", at = @At("RETURN"), cancellable = true)
    private void betterpunching$requiresCorrectToolForDrops(CallbackInfoReturnable<Boolean> pCallbackInfoReturnable) {
        BlockStateBase blockStateBase = (BlockStateBase) (Object) this;
        BlockState blockState = blockStateBase.getBlock().defaultBlockState();
        Boolean override = ToolChecks.getOverride(blockState);

        if (override != null && override != pCallbackInfoReturnable.getReturnValue()) {
            pCallbackInfoReturnable.setReturnValue(override);
        }
    }
}
