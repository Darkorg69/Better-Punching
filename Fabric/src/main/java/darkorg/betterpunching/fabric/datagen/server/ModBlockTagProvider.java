package darkorg.betterpunching.fabric.datagen.server;

import darkorg.betterpunching.common.registry.BetterPunchingTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput pFabricDataOutput, CompletableFuture<HolderLookup.Provider> pRegistriesFuture) {
        super(pFabricDataOutput, pRegistriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        getOrCreateTagBuilder(BetterPunchingTags.Blocks.WOOD)
                .forceAddTag(BlockTags.LOGS)
                .forceAddTag(BlockTags.PLANKS)
                .forceAddTag(BlockTags.WOODEN_DOORS)
                .forceAddTag(BlockTags.WOODEN_SLABS)
                .forceAddTag(BlockTags.WOODEN_STAIRS)
                .forceAddTag(BlockTags.WOODEN_FENCES)
                .forceAddTag(BlockTags.WOODEN_TRAPDOORS)
                .forceAddTag(BlockTags.FENCE_GATES)
                .forceAddTag(BlockTags.BAMBOO_BLOCKS)
                .addOptionalTag(optionalTag("c", "bookshelves"))
                .addOptionalTag(optionalTag("c", "wooden_barrels"))
                .addOptionalTag(optionalTag("forge", "bookshelves"))
                .addOptionalTag(optionalTag("forge", "barrels/wooden"))
                .add(Blocks.BAMBOO,
                        Blocks.BAMBOO_MOSAIC,
                        Blocks.BAMBOO_MOSAIC_SLAB,
                        Blocks.BAMBOO_MOSAIC_STAIRS,
                        Blocks.CHISELED_BOOKSHELF,
                        Blocks.CRAFTING_TABLE,
                        Blocks.CHEST,
                        Blocks.TRAPPED_CHEST,
                        Blocks.COMPOSTER,
                        Blocks.CARTOGRAPHY_TABLE,
                        Blocks.DAYLIGHT_DETECTOR,
                        Blocks.BEE_NEST,
                        Blocks.BEEHIVE,
                        Blocks.SMITHING_TABLE,
                        Blocks.FLETCHING_TABLE,
                        Blocks.JUKEBOX,
                        Blocks.LECTERN,
                        Blocks.LOOM,
                        Blocks.MANGROVE_ROOTS,
                        Blocks.NOTE_BLOCK);

        getOrCreateTagBuilder(BetterPunchingTags.Blocks.GLASS)
                .addOptionalTag(optionalTag("c", "glass_blocks"))
                .addOptionalTag(optionalTag("c", "glass_panes"))
                .addOptionalTag(optionalTag("forge", "glass"))
                .addOptionalTag(optionalTag("forge", "glass_panes"))
                .add(Blocks.SEA_LANTERN,
                        Blocks.GLOWSTONE,
                        Blocks.REDSTONE_LAMP,
                        Blocks.OCHRE_FROGLIGHT,
                        Blocks.VERDANT_FROGLIGHT,
                        Blocks.PEARLESCENT_FROGLIGHT);

        getOrCreateTagBuilder(BetterPunchingTags.Blocks.CACTUS)
                .add(Blocks.CACTUS);

        // Append to the vanilla tag instead of replacing it.
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(Blocks.BEACON, Blocks.REINFORCED_DEEPSLATE, Blocks.FROSTED_ICE, Blocks.TINTED_GLASS);
    }

    private static TagKey<Block> optionalTag(String pNamespace, String pPath) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(pNamespace, pPath));
    }
}
