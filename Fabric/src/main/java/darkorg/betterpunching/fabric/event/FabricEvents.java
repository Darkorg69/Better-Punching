package darkorg.betterpunching.fabric.event;

import darkorg.betterpunching.common.event.ModEvents;
import darkorg.betterpunching.fabric.api.event.FabricPlayerEvent;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;

public class FabricEvents {
    public static void init() {
        onGetDestroySpeed();
        onBlockBreak();
    }

    private static void onGetDestroySpeed() {
        FabricPlayerEvent.GET_DESTROY_SPEED.register(ModEvents::onBreakSpeed);
    }

    private static void onBlockBreak() {
        PlayerBlockBreakEvents.AFTER.register(ModEvents::onBlockBreak);
    }
}
