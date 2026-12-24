package darkorg.betterpunching.fabric.datagen.server;

import darkorg.betterpunching.common.registry.BetterPunchingItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput pDataOutput, CompletableFuture<HolderLookup.Provider> pProvider) {
        super(pDataOutput, pProvider);
    }

    @Override
    public void buildRecipes(RecipeOutput pRecipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, BetterPunchingItems.FLINT_DAGGER.get()).define('#', Items.FLINT).define('/', Items.STICK).pattern(" #").pattern("/ ").unlockedBy("has_flint", has(Items.FLINT)).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BetterPunchingItems.FLINT_PICK.get()).define('#', Items.FLINT).define('/', Items.STICK).pattern("##").pattern("/ ").unlockedBy("has_flint", has(Items.FLINT)).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BetterPunchingItems.FLINT_SPADE.get()).define('#', Items.FLINT).define('/', Items.STICK).pattern("#").pattern("/").unlockedBy("has_flint", has(Items.FLINT)).save(pRecipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, BetterPunchingItems.FLINT_HATCHET.get()).define('#', Items.FLINT).define('/', Items.STICK).pattern("##").pattern("/#").unlockedBy("has_flint", has(Items.FLINT)).save(pRecipeOutput);
    }
}
