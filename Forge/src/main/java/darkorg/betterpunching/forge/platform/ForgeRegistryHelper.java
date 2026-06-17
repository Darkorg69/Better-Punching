package darkorg.betterpunching.forge.platform;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.platform.services.IRegistryHelper;
import darkorg.betterpunching.common.registry.BetterPunchingRegistries;
import darkorg.betterpunching.forge.BetterPunchingForge;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public final class ForgeRegistryHelper implements IRegistryHelper {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, BetterPunching.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BetterPunching.MOD_ID);
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, BetterPunching.MOD_ID);

    @Override
    public void initRegistries() {
        BetterPunchingRegistries.init();

        BLOCKS.register(BetterPunchingForge.MOD_EVENT_BUS);
        ITEMS.register(BetterPunchingForge.MOD_EVENT_BUS);
        MOB_EFFECTS.register(BetterPunchingForge.MOD_EVENT_BUS);
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(ResourceLocation pResourceLocation, Supplier<T> pRegistryObject) {
        return ITEMS.register(pResourceLocation.getPath(), pRegistryObject);
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(ResourceLocation pResourceLocation, Supplier<T> pRegistryObject) {
        return BLOCKS.register(pResourceLocation.getPath(), pRegistryObject);
    }

    @Override
    public <T extends Block> Supplier<T> registerBlockWithBlockItem(ResourceLocation pResourceLocation, Supplier<T> pBlock) {
        return this.registerBlockWithBlockItem(pResourceLocation, pBlock, new Item.Properties());
    }

    @Override
    public <T extends Block> Supplier<T> registerBlockWithBlockItem(ResourceLocation pResourceLocation, Supplier<T> pBlock, Item.Properties pProperties) {
        Supplier<T> toReturn = this.registerBlock(pResourceLocation, pBlock);
        this.registerItem(pResourceLocation, () -> new BlockItem(toReturn.get(), pProperties));
        return toReturn;
    }

    @Override
    public <T extends MobEffect> Supplier<T> registerMobEffect(ResourceLocation pResourceLocation, Supplier<T> pMobEffect) {
        return MOB_EFFECTS.register(pResourceLocation.getPath(), pMobEffect);
    }
}
