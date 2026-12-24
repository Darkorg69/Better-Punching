package darkorg.betterpunching.fabric.mixin;


import darkorg.betterpunching.fabric.api.event.FabricPlayerEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Player.class, priority = 999)
public abstract class MixinPlayer {
    /**
     * Fabric bridge: replays the computed vanilla speed through
     * {@link FabricPlayerEvent#GET_DESTROY_SPEED}.
     */
    @Inject(method = "getDestroySpeed", at = @At(value = "RETURN"), cancellable = true)
    private void betterpunching$getDestroySpeed(BlockState pBlockState, CallbackInfoReturnable<Float> pCallbackInfoReturnable) {
        Player player = (Player) (Object) this;
        float originalSpeed = pCallbackInfoReturnable.getReturnValue();
        float modifiedSpeed = FabricPlayerEvent.GET_DESTROY_SPEED.invoker().onGetDestroySpeed(player.level(), player, pBlockState, originalSpeed);

        if (modifiedSpeed != originalSpeed) {
            pCallbackInfoReturnable.setReturnValue(modifiedSpeed);
        }
    }
}
