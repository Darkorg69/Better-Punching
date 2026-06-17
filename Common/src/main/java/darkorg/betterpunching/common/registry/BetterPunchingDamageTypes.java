package darkorg.betterpunching.common.registry;

import darkorg.betterpunching.common.BetterPunching;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class BetterPunchingDamageTypes {
    public static final ResourceKey<DamageType> SPLINTER = register("splinter");
    public static final ResourceKey<DamageType> BLEEDING = register("bleeding");
    public static final ResourceKey<DamageType> INVALID_PUNCH = register("invalid_punch");

    private static ResourceKey<DamageType> register(String pName) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(BetterPunching.MOD_ID, pName));
    }
}
