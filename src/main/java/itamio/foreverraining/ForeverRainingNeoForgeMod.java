package itamio.foreverraining;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

/**
 * Forever Raining — makes it rain all the time.
 * Unofficial NeoForge port for Minecraft 26.3.
 */
@Mod(ForeverRainingNeoForgeMod.MOD_ID)
public class ForeverRainingNeoForgeMod {
    public static final String MOD_ID = "foreverraining263";

    public ForeverRainingNeoForgeMod(IEventBus eventBus) {
        NeoForge.EVENT_BUS.addListener(this::onServerTick);
    }

    private void onServerTick(ServerTickEvent.Post event) {
        var server = event.getServer();
        for (var level : server.getAllLevels()) {
            if (!level.isRaining()) {
                level.setWeatherParameters(0, 6000, true, false);
            }
        }
    }
}
