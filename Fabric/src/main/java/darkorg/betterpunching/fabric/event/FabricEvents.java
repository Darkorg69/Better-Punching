package darkorg.betterpunching.fabric.event;

import darkorg.betterpunching.common.event.ModEvents;
import darkorg.betterpunching.fabric.api.event.FabricPlayerEvent;

public class FabricEvents {
    public static void init() {
        FabricPlayerEvent.GET_DESTROY_SPEED.register(ModEvents::onBreakSpeed);
    }
}
