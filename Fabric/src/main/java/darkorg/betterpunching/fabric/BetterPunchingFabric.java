package darkorg.betterpunching.fabric;

import darkorg.betterpunching.common.BetterPunching;
import net.fabricmc.api.ModInitializer;

public class BetterPunchingFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        BetterPunching.init();
    }
}
