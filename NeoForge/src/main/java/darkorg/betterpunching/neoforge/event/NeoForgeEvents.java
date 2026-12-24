package darkorg.betterpunching.neoforge.event;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.event.ModEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = BetterPunching.MOD_ID)
public final class NeoForgeEvents {
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed pEvent) {
        pEvent.setNewSpeed(ModEvents.onBreakSpeed(pEvent.getEntity().level(), pEvent.getEntity(), pEvent.getState(), pEvent.getNewSpeed()));
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent pEvent) {
        Player player = pEvent.getPlayer();
        BlockPos pos = pEvent.getPos();
        ModEvents.onBlockBreak(player.level(), player, pos, pEvent.getState(), pEvent.getLevel().getBlockEntity(pos));
    }
}
