package darkorg.betterpunching.fabric.event;

import darkorg.betterpunching.common.registry.BetterPunchingItems;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

public class FabricClientEvents {
    public static void init() {
        ItemGroupEvents.MODIFY_ENTRIES_ALL.register(FabricClientEvents::modifyEntries);
    }

    private static void modifyEntries(CreativeModeTab pCreativeModeTab, FabricItemGroupEntries pEntries) {
        if (pCreativeModeTab == BuiltInRegistries.CREATIVE_MODE_TAB.get(CreativeModeTabs.COMBAT)) {
            pEntries.addBefore(Items.WOODEN_SWORD, BetterPunchingItems.FLINT_DAGGER.get());
            pEntries.addBefore(Items.WOODEN_AXE, BetterPunchingItems.FLINT_HATCHET.get());
        }

        if (pCreativeModeTab == BuiltInRegistries.CREATIVE_MODE_TAB.get(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            pEntries.addBefore(Items.WOODEN_SHOVEL, BetterPunchingItems.FLINT_SPADE.get());
            pEntries.addBefore(Items.WOODEN_SHOVEL, BetterPunchingItems.FLINT_PICK.get());
            pEntries.addBefore(Items.WOODEN_SHOVEL, BetterPunchingItems.FLINT_HATCHET.get());
        }
    }
}
