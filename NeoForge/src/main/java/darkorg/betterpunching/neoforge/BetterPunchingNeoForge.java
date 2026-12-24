package darkorg.betterpunching.neoforge;

import darkorg.betterpunching.common.BetterPunching;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(BetterPunching.MOD_ID)
public final class BetterPunchingNeoForge {
    public static IEventBus MOD_EVENT_BUS;

    public BetterPunchingNeoForge(IEventBus pModEventBus, ModContainer pModContainer) {
        MOD_EVENT_BUS = pModEventBus;
        BetterPunching.init();
    }
}
