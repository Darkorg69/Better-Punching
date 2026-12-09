package darkorg.betterpunching.forge.platform;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.services.IRegistryHelper;
import darkorg.betterpunching.common.registry.BetterPunchingRegistries;
import darkorg.betterpunching.forge.BetterPunchingForge;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public final class ForgeRegistryHelper implements IRegistryHelper {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BetterPunching.MOD_ID);
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, BetterPunching.MOD_ID);

    @Override
    public void initRegistries() {
        BetterPunchingRegistries.init();
        ITEMS.register(BetterPunchingForge.MOD_EVENT_BUS);
        MOB_EFFECTS.register(BetterPunchingForge.MOD_EVENT_BUS);
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(ResourceLocation pResourceLocation, Supplier<T> pRegistryObject) {
        return ITEMS.register(pResourceLocation.getPath(), pRegistryObject);
    }

    @Override
    public <T extends MobEffect> Supplier<T> registerMobEffect(ResourceLocation pResourceLocation, Supplier<T> pMobEffect) {
        return MOB_EFFECTS.register(pResourceLocation.getPath(), pMobEffect);
    }
}
