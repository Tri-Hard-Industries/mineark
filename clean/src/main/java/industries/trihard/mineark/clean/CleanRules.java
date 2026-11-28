package industries.trihard.mineark.clean;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class CleanRules {
    private CleanRules() {
    }

    public static boolean isVanillaMob(Entity entity) {
        return isForbiddenEntityType(entity.getType());
    }

    public static boolean isForbiddenEntityType(net.minecraft.world.entity.EntityType<?> type) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        if (!id.getNamespace().equals("minecraft")) {
            return false;
        }

        return type.getBaseClass() != null
                && LivingEntity.class.isAssignableFrom(type.getBaseClass())
                && !Player.class.isAssignableFrom(type.getBaseClass())
                || id.getPath().equals("iron_golem")
                || id.getPath().equals("copper_golem");
    }
}
