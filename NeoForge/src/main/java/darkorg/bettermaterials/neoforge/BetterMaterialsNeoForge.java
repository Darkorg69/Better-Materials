package darkorg.bettermaterials.neoforge;

import darkorg.bettermaterials.common.BetterMaterials;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(BetterMaterials.MOD_ID)
public final class BetterMaterialsNeoForge {
    public static final String MOD_ID = "bettermaterials";

    public static IEventBus MOD_EVENT_BUS;

    public BetterMaterialsNeoForge(IEventBus pModEventBus, ModContainer pModContainer) {
        MOD_EVENT_BUS = pModEventBus;
        BetterMaterials.init();
        BetterMaterials.initClient();
    }
}
