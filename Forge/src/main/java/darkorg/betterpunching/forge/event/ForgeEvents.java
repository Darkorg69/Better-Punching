package darkorg.betterpunching.forge.event;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.betterpunching.common.event.ModEvents;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BetterPunching.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ForgeEvents {
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        ModEvents.onBreakSpeed(event.getEntity().level(), event.getEntity(), event.getState(), event.getOriginalSpeed());
    }
}
