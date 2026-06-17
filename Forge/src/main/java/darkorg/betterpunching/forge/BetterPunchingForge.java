package darkorg.betterpunching.forge;

import darkorg.betterpunching.common.BetterPunching;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(BetterPunching.MOD_ID)
public class BetterPunchingForge {
    public static IEventBus MOD_EVENT_BUS;

    public BetterPunchingForge(FMLJavaModLoadingContext pFMLJavaModLoadingContext) {
        MOD_EVENT_BUS = pFMLJavaModLoadingContext.getModEventBus();

        BetterPunching.init();
        BetterPunching.initClient();
        BetterPunching.initServer();
        BetterPunching.initDataGenerator();
    }
}
