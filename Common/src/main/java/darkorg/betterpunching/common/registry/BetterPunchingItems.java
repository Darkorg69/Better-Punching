package darkorg.betterpunching.common.registry;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.Services;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;

import java.util.function.Supplier;

public class BetterPunchingItems {
    public static final Supplier<Item> FLINT_DAGGER = BetterPunchingItems.registerItem("flint_dagger", () -> {
        return new SwordItem(BetterPunchingTiers.FLINT, 1, -0.8F, new Item.Properties());
    });
    public static final Supplier<Item> FLINT_SPADE = BetterPunchingItems.registerItem("flint_spade", () -> {
        return new ShovelItem(BetterPunchingTiers.FLINT, 1.5F, -3.0F, new Item.Properties());
    });
    public static final Supplier<Item> FLINT_PICK = BetterPunchingItems.registerItem("flint_pick", () -> {
        return new PickaxeItem(BetterPunchingTiers.FLINT, 1, -2.8F, new Item.Properties());
    });
    public static final Supplier<Item> FLINT_HATCHET = BetterPunchingItems.registerItem("flint_hatchet", () -> {
        return new AxeItem(BetterPunchingTiers.FLINT, 2.5F, -3.2F, new Item.Properties());
    });

    public static void init() {
        BetterPunching.LOGGER.debug("Registering items for mod: " + BetterPunching.MOD_ID);
    }

    private static <T extends Item> Supplier<T> registerItem(String pName, Supplier<T> pItem) {
        ResourceLocation resourceLocation = new ResourceLocation(BetterPunching.MOD_ID, pName);
        Supplier<T> toReturn = Services.REGISTRY_HELPER.registerItem(resourceLocation, pItem);
        BetterPunching.LOGGER.debug("Successfully registered item: [{}]", resourceLocation);
        return toReturn;
    }
}
