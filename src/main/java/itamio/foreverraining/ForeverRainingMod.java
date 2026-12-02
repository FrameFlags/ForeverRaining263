package itamio.foreverraining;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

public class ForeverRainingMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            var level = server.overworld();
            if (!level.isRaining()) {
                server.setWeatherParameters(0, 6000, true, false);
            }
        });
    }
}
