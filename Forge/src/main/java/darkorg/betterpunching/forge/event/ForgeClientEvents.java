package darkorg.betterpunching.forge.event;

import darkorg.betterpunching.common.BetterPunching;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static darkorg.betterpunching.common.registry.BetterPunchingItems.*;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = BetterPunching.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ForgeClientEvents {

    @SubscribeEvent
    public static void onCreativeModeTabEvent(BuildCreativeModeTabContentsEvent pEvent) {
        if (pEvent.getTabKey() == CreativeModeTabs.COMBAT) {
            pEvent.getEntries().putBefore(Items.WOODEN_SWORD.getDefaultInstance(), FLINT_DAGGER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            pEvent.getEntries().putBefore(Items.WOODEN_AXE.getDefaultInstance(), FLINT_HATCHET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (pEvent.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            pEvent.getEntries().putBefore(Items.WOODEN_SHOVEL.getDefaultInstance(), FLINT_SPADE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            pEvent.getEntries().putBefore(Items.WOODEN_SHOVEL.getDefaultInstance(), FLINT_PICK.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            pEvent.getEntries().putBefore(Items.WOODEN_SHOVEL.getDefaultInstance(), FLINT_HATCHET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
}
