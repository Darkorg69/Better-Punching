package darkorg.betterpunching.fabric.datagen.server;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput pDataOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider) {
        super(pDataOutput, pLookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

    }
}