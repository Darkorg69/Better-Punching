package darkorg.betterpunching.neoforge;

import darkorg.betterpunching.common.BetterPunching;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = BetterPunching.MOD_ID, dist = Dist.DEDICATED_SERVER)
public final class BetterPunchingNeoForgeServer {
    public BetterPunchingNeoForgeServer(ModContainer pModContainer) {
        BetterPunching.initServer();
    }
}
