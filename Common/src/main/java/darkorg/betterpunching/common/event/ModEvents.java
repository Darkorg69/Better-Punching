package darkorg.betterpunching.common.event;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.damage.BlockDamageSource;
import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import darkorg.betterpunching.common.registry.BetterPunchingMobEffects;
import darkorg.betterpunching.common.util.BlockChecks;
import darkorg.betterpunching.common.util.HotChecks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class ModEvents {
    public static float onBreakSpeed(Level pLevel, Player pPlayer, BlockState pBlockState, float pOriginalSpeed) {
        applyHotFromLook(pLevel, pPlayer, pBlockState);

        if (BlockChecks.isTechnicallyExcluded(pBlockState)) {
            return pOriginalSpeed;
        }

        ItemStack itemStack = pPlayer.getMainHandItem();

        if (BlockChecks.isWood(pBlockState)
                && BetterPunchingConfig.GAMEPLAY.disablePunchingWood.get()
                && !itemStack.isCorrectToolForDrops(pBlockState)) {
            if (itemStack.isEmpty()) {
                if (BetterPunchingConfig.EFFECTS.splinterFromWood.get()) {
                    applyEffect(pPlayer, holderOf(BetterPunchingMobEffects.SPLINTER.get()), BetterPunchingConfig.EFFECTS.splinterDuration.get());
                }
                applyInvalidPunch(pPlayer, pBlockState, BetterPunchingDamageTypes.WOOD_PUNCH,
                        BetterPunchingConfig.GAMEPLAY.woodPunchDamage.get(),
                        BetterPunchingConfig.GAMEPLAY.enableWoodPunchDamage.get());
            }
            return 0.0F;
        }

        if (BlockChecks.isCactus(pBlockState)
                && BetterPunchingConfig.GAMEPLAY.disablePunchingCactus.get()
                && !pPlayer.isCrouching()
                && itemStack.isEmpty()) {
            if (BetterPunchingConfig.EFFECTS.splinterFromCactus.get()) {
                applyEffect(pPlayer, holderOf(BetterPunchingMobEffects.SPLINTER.get()), BetterPunchingConfig.EFFECTS.splinterDuration.get());
            }
            applyInvalidPunch(pPlayer, pBlockState, BetterPunchingDamageTypes.CACTUS_PUNCH,
                    BetterPunchingConfig.GAMEPLAY.cactusPunchDamage.get(),
                    BetterPunchingConfig.GAMEPLAY.enableCactusPunchDamage.get());
            return 0.0F;
        }

        // Fragile glass shatters even without the correct tool.
        if (BlockChecks.isGlass(pBlockState) && BetterPunchingConfig.GAMEPLAY.fragileGlass.get()) {
            return Float.MAX_VALUE;
        }

        if (pBlockState.requiresCorrectToolForDrops() && !itemStack.isCorrectToolForDrops(pBlockState)) {
            applyInvalidPunch(pPlayer, pBlockState, BetterPunchingDamageTypes.INVALID_PUNCH,
                    BetterPunchingConfig.GAMEPLAY.invalidPunchDamage.get(),
                    BetterPunchingConfig.GAMEPLAY.enableInvalidPunchDamage.get());
            return 0.0F;
        }

        return pOriginalSpeed;
    }

    public static void onBlockBreak(LevelAccessor pLevel, Player pPlayer, BlockPos pPos, BlockState pBlockState, @Nullable BlockEntity pBlockEntity) {
        if (!(pLevel instanceof ServerLevel)
                || BlockChecks.isTechnicallyExcluded(pBlockState)
                || !BlockChecks.isGlass(pBlockState)
                || !pPlayer.getMainHandItem().isEmpty()) {
            return;
        }

        if (BetterPunchingConfig.EFFECTS.bleedingEffect.get()) {
            applyEffect(pPlayer, holderOf(BetterPunchingMobEffects.BLEEDING.get()), BetterPunchingConfig.EFFECTS.bleedingDuration.get());
        }

        applyInvalidPunch(pPlayer, pBlockState, BetterPunchingDamageTypes.GLASS_BREAK,
                BetterPunchingConfig.GAMEPLAY.glassBreakDamage.get(),
                BetterPunchingConfig.GAMEPLAY.enableGlassBreakDamage.get());
    }

    /**
     * Walks the player's look ray and ignites when a hot block or fluid is in front of the player.
     * Hot fluids always ignite. A hot block ignites only with a bare hand when it is the target,
     * and regardless of the held item when the player is punching through it.
     * Fire has no outline, so a normal block raycast does not find it; this checks every step.
     */
    private static void applyHotFromLook(Level pLevel, Player pPlayer, BlockState pTargetState) {
        Vec3 eye = pPlayer.getEyePosition(1.0F);
        Vec3 look = pPlayer.getViewVector(1.0F);
        double reach = pPlayer.isCreative() ? 5.0D : 4.5D;

        for (double distance = 0.0D; distance <= reach; distance += 0.1D) {
            Vec3 point = eye.add(look.scale(distance));
            BlockPos pos = BlockPos.containing(point.x, point.y, point.z);

            FluidState fluidState = pLevel.getFluidState(pos);
            if (BetterPunchingConfig.GAMEPLAY.fireFromFluids.get() && HotChecks.isHot(fluidState)) {
                setPlayerOnFire(pPlayer, BetterPunchingConfig.GAMEPLAY.fireDurationFluid.get());
                return;
            }

            BlockState blockState = pLevel.getBlockState(pos);
            if (BetterPunchingConfig.GAMEPLAY.fireFromBlocks.get() && HotChecks.isHot(blockState)) {
                boolean directHit = pTargetState.getBlock() == blockState.getBlock();
                if (!directHit || pPlayer.getMainHandItem().isEmpty()) {
                    setPlayerOnFire(pPlayer, BetterPunchingConfig.GAMEPLAY.fireDurationBlock.get());
                }
                return;
            }

            if (blockState.isSolidRender(pLevel, pos)) {
                return;
            }
        }
    }

    /**
     * Applies the shared punch effects and, when enabled for this punch type, its damage.
     */
    private static void applyInvalidPunch(Player pPlayer, BlockState pBlockState, ResourceKey<DamageType> pDamageType,
                                          float pDamage, boolean pDamageEnabled) {
        if (!pPlayer.getMainHandItem().isEmpty()) {
            return;
        }

        if (BetterPunchingConfig.EFFECTS.weaknessEffect.get()) {
            applyEffect(pPlayer, MobEffects.WEAKNESS, BetterPunchingConfig.EFFECTS.weaknessDuration.get());
        }

        if (BetterPunchingConfig.EFFECTS.miningFatigueEffect.get()) {
            applyEffect(pPlayer, MobEffects.DIG_SLOWDOWN, BetterPunchingConfig.EFFECTS.miningFatigueDuration.get());
        }

        if (pDamageEnabled) {
            applyDamage(pPlayer, pDamageType, pDamage, pBlockState);
        }
    }

    private static void setPlayerOnFire(Player pPlayer, int pSeconds) {
        if (pSeconds <= 0 || !(pPlayer instanceof ServerPlayer pServerPlayer)) {
            return;
        }
        pServerPlayer.igniteForSeconds(pSeconds);
    }

    private static void applyEffect(Player pPlayer, Holder<MobEffect> pEffect, int pDurationSeconds) {
        if (pDurationSeconds <= 0 || !(pPlayer instanceof ServerPlayer pServerPlayer)) {
            return;
        }

        pServerPlayer.addEffect(new MobEffectInstance(pEffect, pDurationSeconds * 20, 0, false, false, true));
    }

    private static Holder<MobEffect> holderOf(MobEffect pEffect) {
        return BuiltInRegistries.MOB_EFFECT.wrapAsHolder(pEffect);
    }

    private static void applyDamage(Player pPlayer, ResourceKey<DamageType> pDamageType, float pDamage, BlockState pBlockState) {
        if (pDamage <= 0.0F || !(pPlayer instanceof ServerPlayer pServerPlayer)) {
            return;
        }

        Holder<DamageType> holder = pServerPlayer.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(pDamageType);
        pServerPlayer.hurt(new BlockDamageSource(holder, pBlockState), pDamage);
    }
}
