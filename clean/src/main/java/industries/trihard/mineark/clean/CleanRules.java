package industries.trihard.mineark.clean;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class CleanRules {
    private CleanRules() {
    }

    public static boolean isVanillaMob(Entity entity) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        if (!id.getNamespace().equals("minecraft")) {
            return false;
        }

        if (id.getPath().equals("cat") || id.getPath().equals("wolf")) {
            return false;
        }

        return entity instanceof LivingEntity && !(entity instanceof Player)
                || id.getPath().equals("iron_golem")
                || id.getPath().equals("copper_golem");
    }
}
