package darkorg.betterpunching.common.platform.services;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public interface IRegistryHelper {
    void initRegistries();

    <T extends Item> Supplier<T> registerItem(ResourceLocation pResourceLocation, Supplier<T> pItem);

    <T extends MobEffect> Supplier<T> registerMobEffect(ResourceLocation pResourceLocation, Supplier<T> pMobEffect);
}
