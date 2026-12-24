package darkorg.betterpunching.common.registry;

import darkorg.betterpunching.common.BetterPunching;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public abstract class BetterPunchingTags {
    public static class Blocks {
        public static final TagKey<Block> WOOD = createTag("wood");
        public static final TagKey<Block> GLASS = createTag("glass");
        public static final TagKey<Block> CACTUS = createTag("cactus");

        public static final TagKey<Block> HAS_NO_CORRECT_TOOL = createTag("has_no_correct_tool");
        public static final TagKey<Block> REQUIRES_CORRECT_TOOL = createTag("requires_correct_tool");

        private static TagKey<Block> createTag(String pName) {
            return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(BetterPunching.MOD_ID, pName));
        }
    }

    public static class Items {
        private static TagKey<Item> createTag(String pName) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(BetterPunching.MOD_ID, pName));
        }
    }
}
