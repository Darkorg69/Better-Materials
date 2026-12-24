package darkorg.bettermaterials.neoforge.platform;

import darkorg.bettermaterials.common.platform.services.IEventHelper;
import net.neoforged.fml.common.EventBusSubscriber;

public final class NeoForgeEventHelper implements IEventHelper {
    /**
     * On NeoForge, we have no event listeners init, because {@link EventBusSubscriber} handles everything.
     */
    @Override
    public void initListeners() {

    }

    /**
     * On NeoForge, we have no event listeners init, because {@link EventBusSubscriber} handles everything.
     */
    @Override
    public void initClientListeners() {

    }
}
