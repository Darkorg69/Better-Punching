package darkorg.betterpunching.fabric;

import darkorg.betterpunching.common.BetterPunching;
import net.fabricmc.api.DedicatedServerModInitializer;

public class BetterPunchingFabricServer implements DedicatedServerModInitializer {
    @Override
    public void onInitializeServer() {
        BetterPunching.initServer();
    }
}
