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
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.block.state.BlockState;

public final class DodoEntity extends Chicken {
    public DodoEntity(EntityType<? extends Chicken> type, Level level) {
        super(type, level);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        // Match the model's full body and long bill so collision and culling bounds fit it.
        return isBaby()
                ? EntityDimensions.scalable(0.88f, 0.90f)
                : EntityDimensions.scalable(1.60f, 1.63f);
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
    public void playSound(SoundEvent sound, float volume, float pitch) {
        // Chicken's inherited egg-laying routine plays this directly. Keep its egg mechanics,
        // but replace the last chicken-specific sound with the Dodo call used elsewhere.
        if (sound == SoundEvents.CHICKEN_EGG) {
            sound = SoundEvents.PARROT_AMBIENT;
        }
        super.playSound(sound, volume, pitch);
    }

    @Override
    public DodoEntity getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.DODO.create(level, EntitySpawnReason.BREEDING);
    }
}
