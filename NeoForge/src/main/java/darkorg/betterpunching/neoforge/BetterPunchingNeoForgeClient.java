package darkorg.betterpunching.neoforge;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.neoforge.event.NeoForgeClientEvents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = BetterPunching.MOD_ID, dist = Dist.CLIENT)
public final class BetterPunchingNeoForgeClient {
    public BetterPunchingNeoForgeClient(ModContainer pModContainer, IEventBus pModEventBus) {
        pModEventBus.addListener(NeoForgeClientEvents::onCreativeModeTabContents);
        BetterPunching.initClient();
    }
}
