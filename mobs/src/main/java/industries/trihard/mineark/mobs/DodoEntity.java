package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public final class DodoEntity extends Chicken {
    public DodoEntity(EntityType<? extends Chicken> type, Level level) {
        super(type, level);
    }

    // Dodos keep the chicken AI and egg/breeding mechanics, but use larger
    // ground-bird sounds rather than chicken calls and footsteps.
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.PARROT_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.PARROT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.PARROT_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        playSound(SoundEvents.PIG_STEP.value(), 0.15f, 0.8f);
    }

    @Override
    public DodoEntity getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.DODO.create(level, EntitySpawnReason.BREEDING);
    }
}
