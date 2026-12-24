package darkorg.betterpunching.fabric.datagen.server;

import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;

import java.util.concurrent.CompletableFuture;

public class ModDamageTypeTagProvider extends FabricTagProvider<DamageType> {
    public ModDamageTypeTagProvider(FabricDataOutput pFabricDataOutput, CompletableFuture<HolderLookup.Provider> pRegistriesFuture) {
        super(pFabricDataOutput, Registries.DAMAGE_TYPE, pRegistriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        getOrCreateTagBuilder(DamageTypeTags.NO_KNOCKBACK)
                .add(BetterPunchingDamageTypes.BLEEDING)
                .add(BetterPunchingDamageTypes.CACTUS_PUNCH)
                .add(BetterPunchingDamageTypes.GLASS_BREAK)
                .add(BetterPunchingDamageTypes.INVALID_PUNCH)
                .add(BetterPunchingDamageTypes.SPLINTER)
                .add(BetterPunchingDamageTypes.WOOD_PUNCH);
    }
}
