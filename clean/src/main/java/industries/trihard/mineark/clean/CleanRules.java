package industries.trihard.mineark.clean;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class CleanRules {
    private CleanRules() {
    }

    public static boolean isVanillaMob(Entity entity) {
        return entity instanceof LivingEntity
                && !(entity instanceof Player)
                && BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getNamespace().equals("minecraft");
    }
}
