package darkorg.betterpunching.common.effect;

import darkorg.betterpunching.common.config.BetterPunchingConfig;
import darkorg.betterpunching.common.registry.BetterPunchingDamageTypes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class SplinterEffect extends MobEffect {
    public SplinterEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
    }

    @Override
    public boolean applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        pLivingEntity.hurt(pLivingEntity.damageSources().source(BetterPunchingDamageTypes.SPLINTER), BetterPunchingConfig.EFFECTS.splinterDamage.get() * (pAmplifier + 1));
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int pDuration, int pAmplifier) {
        int i = 50 >> pAmplifier;
        if (i > 0) {
            return pDuration % i == 0;
        }
        return true;
    }
}
