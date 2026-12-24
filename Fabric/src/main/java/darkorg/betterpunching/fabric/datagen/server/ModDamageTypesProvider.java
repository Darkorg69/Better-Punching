package darkorg.betterpunching.fabric.datagen.server;

import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypesProvider extends FabricDynamicRegistryProvider {
    public ModDamageTypesProvider(FabricDataOutput pFabricDataOutput, CompletableFuture<HolderLookup.Provider> pRegistriesFuture) {
        super(pFabricDataOutput, pRegistriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider pRegistries, Entries pEntries) {
        pEntries.add(BetterPunchingDamageTypes.BLEEDING, ModDamageTypeBootstrap.create("betterpunching.bleeding"));
        pEntries.add(BetterPunchingDamageTypes.CACTUS_PUNCH, ModDamageTypeBootstrap.create("betterpunching.cactus_punch"));
        pEntries.add(BetterPunchingDamageTypes.GLASS_BREAK, ModDamageTypeBootstrap.create("betterpunching.glass_break"));
        pEntries.add(BetterPunchingDamageTypes.INVALID_PUNCH, ModDamageTypeBootstrap.create("betterpunching.invalid_punch"));
        pEntries.add(BetterPunchingDamageTypes.SPLINTER, ModDamageTypeBootstrap.create("betterpunching.splinter"));
        pEntries.add(BetterPunchingDamageTypes.WOOD_PUNCH, ModDamageTypeBootstrap.create("betterpunching.wood_punch"));
    }

    @Override
    public String getName() {
        return "Better Punching Damage Types";
    }
}
