package darkorg.betterpunching.common;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.platform.Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BetterPunching {
    public static final String MOD_ID = "betterpunching";
    public static final String MOD_NAME = "Better Punching";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static void init() {
        LOGGER.debug("COMMON initialization started on {}! We are currently in a {} environment!",
                Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());

        BetterPunchingConfig.registerAll();
        LOGGER.debug("Registered configs for mod: {}", BetterPunching.MOD_ID);
        Services.REGISTRY_HELPER.initRegistries();
        Services.EVENT_HELPER.initListeners();
    }

    public static void initClient() {
        LOGGER.debug("CLIENT initialization started on {}! We are currently in a {} environment!",
                Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());

        Services.EVENT_HELPER.initClientListeners();
    }

    public static void initServer() {
        LOGGER.debug("SERVER initialization started on {}! We are currently in a {} environment!",
                Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());
    }

    public static void initDataGenerator() {
        LOGGER.debug("DATA_GENERATOR initialization started on {}! We are currently in a {} environment!",
                Services.PLATFORM_HELPER.getPlatformName(), Services.PLATFORM_HELPER.getEnvironmentName());
    }
}
