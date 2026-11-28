package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.level.Level;

public final class DodoEntity extends Chicken {
    public DodoEntity(EntityType<? extends Chicken> type, Level level) {
        super(type, level);
    }

    @Override
    public DodoEntity getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.DODO.create(level, EntitySpawnReason.BREEDING);
    }
}
