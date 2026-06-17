package darkorg.betterpunching.fabric;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.fabric.datagen.client.ModLanguageProvider;
import darkorg.betterpunching.fabric.datagen.client.ModModelProvider;
import darkorg.betterpunching.fabric.datagen.loot.ModBlockLootTableProvider;
import darkorg.betterpunching.fabric.datagen.server.ModBlockTagProvider;
import darkorg.betterpunching.fabric.datagen.server.ModItemTagProvider;
import darkorg.betterpunching.fabric.datagen.server.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class BetterPunchingFabricDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator pFabricDataGenerator) {
        BetterPunching.initDataGenerator();

        FabricDataGenerator.Pack pack = pFabricDataGenerator.createPack();
        //Client data
        pack.addProvider(ModLanguageProvider::new);
        pack.addProvider(ModModelProvider::new);
        //Server data
        pack.addProvider(ModBlockLootTableProvider::new);
        pack.addProvider(ModBlockTagProvider::new);
        pack.addProvider(ModItemTagProvider::new);
        pack.addProvider(ModRecipeProvider::new);
    }
}
