package darkorg.betterpunching.common.platform;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.services.IConfigHelper;
import darkorg.betterpunching.common.platform.services.IEventHelper;
import darkorg.betterpunching.common.platform.services.IPlatformHelper;
import darkorg.betterpunching.common.platform.services.IRegistryHelper;

import java.util.ServiceLoader;

public abstract class Services {
    public static final IConfigHelper CONFIG_HELPER = load(IConfigHelper.class);
    public static final IEventHelper EVENT_HELPER = load(IEventHelper.class);
    public static final IPlatformHelper PLATFORM_HELPER = load(IPlatformHelper.class);
    public static final IRegistryHelper REGISTRY_HELPER = load(IRegistryHelper.class);

    public static <T> T load(Class<T> pService) {
        final T loadedService = ServiceLoader.load(pService).findFirst().orElseThrow(() -> {
            return new NullPointerException("Failed to load service for " + pService.getName());
        });

        BetterPunching.LOGGER.debug("Loaded {} for service {}", loadedService, pService);
        return loadedService;
    }
}