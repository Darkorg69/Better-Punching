package darkorg.betterpunching.fabric.api.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Fabric-only break-speed hook; NeoForge uses {@code PlayerEvent.BreakSpeed} instead.
 */
public final class FabricPlayerEvent {
    public static final Event<GetDestroySpeed> GET_DESTROY_SPEED = EventFactory.createArrayBacked(GetDestroySpeed.class, pCallbacks -> {
        return (Level pLevel, Player pPlayer, BlockState pBlockState, float pOriginalSpeed) -> {
            float modifiedSpeed = pOriginalSpeed;

            for (GetDestroySpeed callback : pCallbacks) {
                float newSpeed = callback.onGetDestroySpeed(pLevel, pPlayer, pBlockState, modifiedSpeed);
                if (newSpeed != modifiedSpeed) {
                    modifiedSpeed = newSpeed;
                }
            }

            return modifiedSpeed;
        };
    });

    @FunctionalInterface
    public interface GetDestroySpeed {
        float onGetDestroySpeed(Level pLevel, Player pPlayer, BlockState pBlockState, float pDestroySpeed);
    }
}