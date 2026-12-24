package darkorg.betterpunching.fabric.datagen.server;

import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypeBootstrap {
    public static void bootstrap(BootstrapContext<DamageType> pContext) {
        pContext.register(BetterPunchingDamageTypes.BLEEDING, create("betterpunching.bleeding"));
        pContext.register(BetterPunchingDamageTypes.CACTUS_PUNCH, create("betterpunching.cactus_punch"));
        pContext.register(BetterPunchingDamageTypes.GLASS_BREAK, create("betterpunching.glass_break"));
        pContext.register(BetterPunchingDamageTypes.INVALID_PUNCH, create("betterpunching.invalid_punch"));
        pContext.register(BetterPunchingDamageTypes.SPLINTER, create("betterpunching.splinter"));
        pContext.register(BetterPunchingDamageTypes.WOOD_PUNCH, create("betterpunching.wood_punch"));
    }

    public static DamageType create(String pMessageId) {
        return new DamageType(pMessageId, DamageScaling.WHEN_CAUSED_BY_LIVING_NON_PLAYER, 0.1F);
    }
}
