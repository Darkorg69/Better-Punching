package darkorg.betterpunching.common.damage;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public class BlockDamageSource extends DamageSource {
    private final BlockState blockState;

    public BlockDamageSource(Holder<DamageType> pType, BlockState pBlockState) {
        super(pType);
        this.blockState = pBlockState;
    }

    @Override
    public @NotNull Component getLocalizedDeathMessage(LivingEntity pLivingEntity) {
        String blockName = blockState.getBlock().getName().getString().toLowerCase(Locale.ROOT);
        return Component.translatable("death.attack." + this.getMsgId() + ".block", pLivingEntity.getDisplayName(), blockName);
    }
}
