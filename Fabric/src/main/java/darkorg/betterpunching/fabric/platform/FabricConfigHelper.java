package darkorg.betterpunching.fabric.platform;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.platform.services.IConfigHelper;
import fuzs.forgeconfigapiport.api.config.v2.ForgeConfigRegistry;
import fuzs.forgeconfigapiport.api.config.v2.ModConfigEvents;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.config.ModConfig;

public class FabricConfigHelper implements IConfigHelper {
    @Override
    public void initClientConfigs() {
        //registerClientConfig(BetterDurabilityConfig.CLIENT_SPEC, BetterDurabilityConfig.CLIENT_CONFIG_FILE_NAME);
    }

    @Override
    public void initServerConfigs() {
        registerServerConfig(BetterPunchingConfig.GAMEPLAY_SPEC, BetterPunchingConfig.GAMEPLAY_CONFIG_FILE_NAME);
    }

    @Override
    public void registerClientConfig(ForgeConfigSpec pConfigSpec, String pFileName) {
        ForgeConfigRegistry.INSTANCE.register(BetterPunching.MOD_ID, ModConfig.Type.CLIENT, pConfigSpec, pFileName);
    }

    @Override
    public void registerServerConfig(ForgeConfigSpec pConfigSpec, String pFileName) {
        ForgeConfigRegistry.INSTANCE.register(BetterPunching.MOD_ID, ModConfig.Type.SERVER, pConfigSpec, pFileName);
    }

    @Override
    public void initListeners() {
        ModConfigEvents.loading(BetterPunching.MOD_ID).register(pModConfig -> {
            BetterPunching.LOGGER.debug("Loading mod configuration file: {}", pModConfig.getFileName());
        });

        ModConfigEvents.reloading(BetterPunching.MOD_ID).register(pModConfig -> {
            BetterPunching.LOGGER.debug("Reloading mod configuration file: {}", pModConfig.getFileName());
        });

        ModConfigEvents.unloading(BetterPunching.MOD_ID).register(pModConfig -> {
            BetterPunching.LOGGER.debug("Unloading mod configuration file: {}", pModConfig.getFileName());
        });
    }
}
