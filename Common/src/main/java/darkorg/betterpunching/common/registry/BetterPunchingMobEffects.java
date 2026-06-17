package darkorg.betterpunching.common.registry;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.effect.BleedingEffect;
import darkorg.betterpunching.common.effect.SplinterEffect;
import darkorg.betterpunching.common.platform.Services;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import java.util.function.Supplier;

public class BetterPunchingMobEffects {

    public static final Supplier<MobEffect> BLEEDING = registerMobEffect("bleeding", () -> {
        return new BleedingEffect(MobEffectCategory.HARMFUL, 0x8A0303);
    });

    public static final Supplier<MobEffect> SPLINTER = registerMobEffect("splinter", () -> {
        return new SplinterEffect(MobEffectCategory.HARMFUL, 0xA3713F);
    });

    public static void init() {
        BetterPunching.LOGGER.debug("Registering effects for mod: " + BetterPunching.MOD_ID);
    }

    private static <T extends MobEffect> Supplier<T> registerMobEffect(String pName, Supplier<T> pMobEffect) {
        ResourceLocation resourceLocation = new ResourceLocation(BetterPunching.MOD_ID, pName);
        Supplier<T> toReturn = Services.REGISTRY_HELPER.registerMobEffect(resourceLocation, pMobEffect);
        BetterPunching.LOGGER.debug("Successfully registered item: [{}]", resourceLocation);
        return toReturn;
    }
}