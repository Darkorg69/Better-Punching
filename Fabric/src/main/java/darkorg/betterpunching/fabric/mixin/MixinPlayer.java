package darkorg.betterpunching.fabric.mixin;


import darkorg.betterpunching.fabric.api.event.FabricPlayerEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(value = Player.class, priority = 999)
public abstract class MixinPlayer {
    /**
     * Fabric bridge: replays the captured vanilla speed through
     * {@link FabricPlayerEvent#GET_DESTROY_SPEED}.
     */
    @Inject(method = "getDestroySpeed", at = @At(value = "RETURN"), cancellable = true, locals = LocalCapture.CAPTURE_FAILSOFT)
    public void Player_getDestroySpeed(BlockState pBlockState, CallbackInfoReturnable<Float> pCallbackInfoReturnable, float pOriginalSpeed) {
        Player player = (Player) (Object) this;
        float modifiedSpeed = FabricPlayerEvent.GET_DESTROY_SPEED.invoker().onGetDestroySpeed(player.getCommandSenderWorld(), player, pBlockState, pOriginalSpeed);

        if (modifiedSpeed != pOriginalSpeed) {
            pCallbackInfoReturnable.setReturnValue(modifiedSpeed);
        }
    }
}