package darkorg.betterpunching.forge.event;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.event.ModEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BetterPunching.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeEvents {
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        event.setNewSpeed(ModEvents.onBreakSpeed(event.getEntity().level(), event.getEntity(), event.getState(), event.getNewSpeed()));
    }

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent pEvent) {
        Player player = pEvent.getPlayer();
        BlockPos pos = pEvent.getPos();
        ModEvents.onBlockBreak(player.level(), player, pos, pEvent.getState(), pEvent.getLevel().getBlockEntity(pos));
    }
}
