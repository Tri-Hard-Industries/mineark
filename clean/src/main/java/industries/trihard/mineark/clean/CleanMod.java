package industries.trihard.mineark.clean;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
public final class CleanMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (CleanRules.isVanillaMob(entity)) {
                entity.discard();
            }
        });
    }
}
