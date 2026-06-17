package darkorg.betterpunching.fabric.platform;


import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.services.IEventHelper;
import darkorg.betterpunching.fabric.event.FabricClientEvents;
import darkorg.betterpunching.fabric.event.FabricEvents;

public class FabricEventHelper implements IEventHelper {
    @Override
    public void initListeners() {
        BetterPunching.LOGGER.debug("Registering event listeners for Fabric");
        FabricEvents.init();
    }

    @Override
    public void initClientListeners() {
        BetterPunching.LOGGER.debug("Registering client event listeners for Fabric");
        FabricClientEvents.init();
    }
}