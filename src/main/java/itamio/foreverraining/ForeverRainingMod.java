package itamio.foreverraining;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("foreverraining263")
public class ForeverRainingMod {
    public ForeverRainingMod() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        var level = event.getServer().overworld();
        if (!level.isRaining()) {
            level.setWeatherParameters(0, 6000, true, false);
        }
    }
}
