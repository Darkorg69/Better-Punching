package darkorg.betterpunching.common.event;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import darkorg.betterpunching.common.registry.BetterPunchingMobEffects;
import darkorg.betterpunching.common.registry.BetterPunchingTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;

public class ModEvents {
    public static float onBreakSpeed(Level pLevel, Player pPlayer, BlockState pBlockState, float pOriginalSpeed) {
        Block block = pBlockState.getBlock();

        if (!(block instanceof AirBlock) && !(block instanceof SnowLayerBlock && pBlockState.getValue(SnowLayerBlock.LAYERS) >= 8) && block.getSpeedFactor() != 0.0F) {
            ItemStack itemStack = pPlayer.getMainHandItem();

            if (block instanceof CactusBlock || pBlockState.is(Blocks.CACTUS)) {
                if (itemStack.isEmpty() && !pPlayer.isCrouching()) {
                    pPlayer.addEffect(new MobEffectInstance(BetterPunchingMobEffects.SPLINTER.get(), BetterPunchingConfig.GAMEPLAY.splinterDuration.get() * 20, BetterPunchingConfig.GAMEPLAY.splinterAmplifier.get(), false, false, true));
                    return -1.0F;
                }
            }

            if (block instanceof AbstractGlassBlock) {
                if (itemStack.isEmpty()) {
                    pPlayer.addEffect(new MobEffectInstance(BetterPunchingMobEffects.BLEEDING.get(), BetterPunchingConfig.GAMEPLAY.bleedingDuration.get() * 20, BetterPunchingConfig.GAMEPLAY.bleedingAmplifier.get(), false, false, true));
                }
                return Float.MAX_VALUE;
            }

            if (!itemStack.isCorrectToolForDrops(pBlockState)) {
                if (pBlockState.is(BetterPunchingTags.Blocks.WOOD) && BetterPunchingConfig.GAMEPLAY.punchWoodEnabled.get()) {
                    if (itemStack.isEmpty()) {
                        pPlayer.addEffect(new MobEffectInstance(BetterPunchingMobEffects.SPLINTER.get(), BetterPunchingConfig.GAMEPLAY.splinterDuration.get() * 20, BetterPunchingConfig.GAMEPLAY.splinterAmplifier.get(), false, false, true));
                    }
                    return -1.0F;
                } else {
                    if (pBlockState.requiresCorrectToolForDrops()) {
                        if (itemStack.isEmpty()) {
                            pPlayer.hurt(pPlayer.damageSources().source(BetterPunchingDamageTypes.INVALID_PUNCH), BetterPunchingConfig.GAMEPLAY.invalidPunchDamage.get().floatValue());
                        }
                        return -1.0F;
                    }
                }
            }
        }
        return pOriginalSpeed;
    }
}