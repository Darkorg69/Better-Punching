package darkorg.betterpunching.fabric.datagen.client;

import darkorg.betterpunching.common.registry.BetterPunchingItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput pDataOutput) {
        super(pDataOutput);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators pBlockModelGenerators) {
    }

    @Override
    public void generateItemModels(ItemModelGenerators pItemModelGenerators) {
        pItemModelGenerators.generateFlatItem(BetterPunchingItems.FLINT_DAGGER.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        pItemModelGenerators.generateFlatItem(BetterPunchingItems.FLINT_HATCHET.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        pItemModelGenerators.generateFlatItem(BetterPunchingItems.FLINT_PICK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        pItemModelGenerators.generateFlatItem(BetterPunchingItems.FLINT_SPADE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
