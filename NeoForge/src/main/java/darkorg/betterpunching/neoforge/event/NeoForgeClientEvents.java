package darkorg.betterpunching.neoforge.event;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import static darkorg.betterpunching.common.registry.BetterPunchingItems.*;

public final class NeoForgeClientEvents {
    public static void onCreativeModeTabContents(BuildCreativeModeTabContentsEvent pEvent) {
        if (pEvent.getTabKey() == CreativeModeTabs.COMBAT) {
            pEvent.insertBefore(Items.WOODEN_SWORD.getDefaultInstance(), FLINT_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            pEvent.insertBefore(Items.WOODEN_AXE.getDefaultInstance(), FLINT_HATCHET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (pEvent.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            pEvent.insertBefore(Items.WOODEN_SHOVEL.getDefaultInstance(), FLINT_SPADE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            pEvent.insertBefore(Items.WOODEN_SHOVEL.getDefaultInstance(), FLINT_PICK.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            pEvent.insertBefore(Items.WOODEN_SHOVEL.getDefaultInstance(), FLINT_HATCHET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
}
