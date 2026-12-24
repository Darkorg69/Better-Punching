package darkorg.betterpunching.common.registry;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.Services;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;

import java.util.function.Supplier;

public class BetterPunchingItems {
    public static final Supplier<Item> FLINT_DAGGER = BetterPunchingItems.registerItem("flint_dagger", () -> new SwordItem(BetterPunchingTiers.FLINT, new Item.Properties().attributes(SwordItem.createAttributes(BetterPunchingTiers.FLINT, 1, -0.8F))));
    public static final Supplier<Item> FLINT_SPADE = BetterPunchingItems.registerItem("flint_spade", () -> new ShovelItem(BetterPunchingTiers.FLINT, new Item.Properties().attributes(DiggerItem.createAttributes(BetterPunchingTiers.FLINT, 1.5F, -3.0F))));
    public static final Supplier<Item> FLINT_PICK = BetterPunchingItems.registerItem("flint_pick", () -> new PickaxeItem(BetterPunchingTiers.FLINT, new Item.Properties().attributes(DiggerItem.createAttributes(BetterPunchingTiers.FLINT, 1, -2.8F))));
    public static final Supplier<Item> FLINT_HATCHET = BetterPunchingItems.registerItem("flint_hatchet", () -> new AxeItem(BetterPunchingTiers.FLINT, new Item.Properties().attributes(DiggerItem.createAttributes(BetterPunchingTiers.FLINT, 2.5F, -3.2F))));

    public static void init() {
        BetterPunching.LOGGER.debug("Registering items for mod: " + BetterPunching.MOD_ID);
    }

    private static <T extends Item> Supplier<T> registerItem(String pName, Supplier<T> pItem) {
        ResourceLocation resourceLocation = ResourceLocation.fromNamespaceAndPath(BetterPunching.MOD_ID, pName);
        Supplier<T> toReturn = Services.REGISTRY_HELPER.registerItem(resourceLocation, pItem);
        BetterPunching.LOGGER.debug("Successfully registered item: [{}]", resourceLocation);
        return toReturn;
    }
}