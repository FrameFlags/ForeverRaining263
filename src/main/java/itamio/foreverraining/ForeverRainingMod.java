package itamio.foreverraining;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@Mod("foreverraining263")
public class ForeverRainingMod {
    public ForeverRainingMod(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(this::onServerTick);
    }

    private void onServerTick(ServerTickEvent.Post event) {
        var server = event.getServer();
        var level = server.overworld();
        if (!level.isRaining()) {
            server.setWeatherParameters(0, 6000, true, false);
        }
    }
}
