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

        private static TagKey<Block> createTag(String pName) {
            return TagKey.create(Registries.BLOCK, new ResourceLocation(BetterPunching.MOD_ID, pName));
        }
    }

    public static class Items {
        private static TagKey<Item> createTag(String pName) {
            return TagKey.create(Registries.ITEM, new ResourceLocation(BetterPunching.MOD_ID, pName));
        }
    }
}
