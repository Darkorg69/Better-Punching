package darkorg.betterpunching.fabric.datagen.client;

import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import darkorg.betterpunching.common.registry.BetterPunchingItems;
import darkorg.betterpunching.common.registry.BetterPunchingMobEffects;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLanguageProvider extends FabricLanguageProvider {
    public ModLanguageProvider(FabricDataOutput pOutput, CompletableFuture<HolderLookup.Provider> pProvider) {
        super(pOutput, pProvider);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider pProvider, TranslationBuilder pBuilder) {
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.BLEEDING.location().toLanguageKey(), "%1$s bled to death.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.SPLINTER.location().toLanguageKey(), "%1$s died from a splinter in their hand.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.INVALID_PUNCH.location().toLanguageKey() + ".block", "%1$s punched %2$s too hard.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.WOOD_PUNCH.location().toLanguageKey() + ".block", "%1$s discovered that %2$s is harder than their fists.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.CACTUS_PUNCH.location().toLanguageKey() + ".block", "%1$s pricked themselves on %2$s.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.GLASS_BREAK.location().toLanguageKey() + ".block", "%1$s was shattered by the consequences of breaking %2$s.");
        pBuilder.add(BetterPunchingMobEffects.BLEEDING.get(), "Bleeding");
        pBuilder.add(BetterPunchingMobEffects.SPLINTER.get(), "Splinter");
        pBuilder.add(BetterPunchingItems.FLINT_DAGGER.get(), "Flint Dagger");
        pBuilder.add(BetterPunchingItems.FLINT_HATCHET.get(), "Flint Hatchet");
        pBuilder.add(BetterPunchingItems.FLINT_PICK.get(), "Flint Pick");
        pBuilder.add(BetterPunchingItems.FLINT_SPADE.get(), "Flint Spade");
    }
}
