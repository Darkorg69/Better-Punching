package darkorg.betterpunching.neoforge.platform;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.services.IRegistryHelper;
import darkorg.betterpunching.common.registry.BetterPunchingRegistries;
import darkorg.betterpunching.neoforge.BetterPunchingNeoForge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class NeoForgeRegistryHelper implements IRegistryHelper {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, BetterPunching.MOD_ID);
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, BetterPunching.MOD_ID);

    @Override
    public void initRegistries() {
        BetterPunchingRegistries.init();
        ITEMS.register(BetterPunchingNeoForge.MOD_EVENT_BUS);
        MOB_EFFECTS.register(BetterPunchingNeoForge.MOD_EVENT_BUS);
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(ResourceLocation pResourceLocation, Supplier<T> pItem) {
        return ITEMS.register(pResourceLocation.getPath(), pItem);
    }

    @Override
    public <T extends MobEffect> Supplier<T> registerMobEffect(ResourceLocation pResourceLocation, Supplier<T> pMobEffect) {
        return MOB_EFFECTS.register(pResourceLocation.getPath(), pMobEffect);
    }
}
