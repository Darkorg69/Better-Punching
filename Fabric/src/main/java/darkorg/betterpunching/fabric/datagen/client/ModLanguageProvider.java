package darkorg.betterpunching.fabric.datagen.client;

import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import darkorg.betterpunching.common.registry.BetterPunchingMobEffects;
import darkorg.betterpunching.common.registry.BetterPunchingItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

public class ModLanguageProvider extends FabricLanguageProvider {
    public ModLanguageProvider(FabricDataOutput pOutput) {
        super(pOutput);
    }

    @Override
    public void generateTranslations(TranslationBuilder pBuilder) {
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.BLEEDING.location().toLanguageKey(), "%1$s bled to death.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.INVALID_PUNCH.location().toLanguageKey(), "%1$s punched a block too hard.");
        pBuilder.add("death.attack." + BetterPunchingDamageTypes.SPLINTER.location().toLanguageKey(), "%1$s died from a splinter in their hand.");
        pBuilder.add(BetterPunchingMobEffects.BLEEDING.get(), "Bleeding");
        pBuilder.add(BetterPunchingMobEffects.SPLINTER.get(), "Splinter");
        pBuilder.add(BetterPunchingItems.FLINT_DAGGER.get(), "Flint Dagger");
        pBuilder.add(BetterPunchingItems.FLINT_HATCHET.get(), "Flint Hatchet");
        pBuilder.add(BetterPunchingItems.FLINT_PICK.get(), "Flint Pick");
        pBuilder.add(BetterPunchingItems.FLINT_SPADE.get(), "Flint Spade");
        pBuilder.add("itemGroup.better_punching", "Better Punching");
    }
}
