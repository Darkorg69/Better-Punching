package darkorg.betterpunching.fabric.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput pDataOutput, CompletableFuture<HolderLookup.Provider> pProvider) {
        super(pDataOutput, pProvider);
    }

    @Override
    public void generate() {

    }
}
