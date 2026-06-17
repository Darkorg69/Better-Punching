package darkorg.betterpunching.fabric;

import darkorg.betterpunching.common.BetterPunching;
import net.fabricmc.api.ClientModInitializer;

public class BetterPunchingFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BetterPunching.initClient();
    }
}
