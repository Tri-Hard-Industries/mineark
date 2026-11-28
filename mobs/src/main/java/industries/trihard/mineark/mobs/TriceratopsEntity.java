package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.EatBlockGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.level.Level;

public final class TriceratopsEntity extends Llama {
    public TriceratopsEntity(EntityType<? extends Llama> type, Level level) {
        super(type, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        goalSelector.removeAllGoals(goal -> goal instanceof RangedAttackGoal);
        goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.15, true));
        goalSelector.addGoal(8, new EatBlockGoal(this));

        targetSelector.removeAllGoals(goal -> true);
        targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers(TriceratopsEntity.class));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Llama.createAttributes()
                .add(Attributes.MAX_HEALTH, 45.0)
                .add(Attributes.ATTACK_DAMAGE, 9.0)
                .add(Attributes.MOVEMENT_SPEED, 0.2);
    }

    @Override
    public boolean canMate(Animal other) {
        return other instanceof TriceratopsEntity && super.canMate(other);
    }

    @Override
    public TriceratopsEntity getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.TRICERATOPS.create(level, EntitySpawnReason.BREEDING);
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, net.minecraft.world.entity.Entity target) {
        boolean hit = super.doHurtTarget(level, target);
        if (hit) {
            double dx = target.getX() - getX();
            double dz = target.getZ() - getZ();
            double length = Math.max(0.001, Math.sqrt(dx * dx + dz * dz));
            target.push(dx / length * 0.8, 0.25, dz / length * 0.8);
        }
        return hit;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        // The Triceratops uses its horns at close range and never spits.
    }
}
