package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import java.util.EnumSet;

/** Hostile, bee-flight-based Meganeura prototype. */
public final class MeganeuraEntity extends Bee {
    public MeganeuraEntity(EntityType<? extends Bee> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Bee.createAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.ATTACK_DAMAGE, 2.0)
                .add(Attributes.MOVEMENT_SPEED, 0.42);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

    @Override
    public boolean canMate(Animal other) {
        return false;
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        return InteractionResult.PASS;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new HoverGoal());
        this.goalSelector.addGoal(0, new StrikeAndRetreatGoal());
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        boolean hit = target.hurtServer(level, damageSources().mobAttack(this), 2.0f);
        if (hit && target instanceof net.minecraft.world.entity.LivingEntity living) {
            living.addEffect(new MobEffectInstance(MobEffects.POISON, 80, 0), this);
        }
        return hit;
    }

    private final class HoverGoal extends Goal {
        private int pause;
        private Vec3 hoverPoint;
        HoverGoal() { setFlags(EnumSet.of(Flag.MOVE)); }
        public boolean canUse() { return getTarget() == null; }
        @Override
        public boolean requiresUpdateEveryTick() { return true; }

        public void tick() {
            if (pause-- > 0 && hoverPoint != null) {
                getMoveControl().setWantedPosition(hoverPoint.x, hoverPoint.y, hoverPoint.z, 1.2);
                return;
            }
            var random = getRandom();
            double x = getX() + random.nextDouble() * 8 - 4;
            double z = getZ() + random.nextDouble() * 8 - 4;
            double y = getY() + (onGround() ? 1.8 : random.nextDouble() * 2 - 1);
            if (!level().noCollision(MeganeuraEntity.this, getBoundingBox().move(x - getX(), y - getY(), z - getZ()))) {
                hoverPoint = position();
                return;
            }
            hoverPoint = new Vec3(x, y, z);
            getMoveControl().setWantedPosition(x, y, z, 1.2);
            pause = 5 + random.nextInt(9);
        }
    }

    private final class StrikeAndRetreatGoal extends Goal {
        private int cooldown;
        private int retreatTicks;

        private StrikeAndRetreatGoal() {
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            return getTarget() != null && getTarget().isAlive();
        }

        @Override
        public boolean canContinueToUse() {
            return canUse();
        }

        @Override
        public boolean requiresUpdateEveryTick() { return true; }

        public void tick() {
            var target = getTarget();
            if (target == null) return;
            getLookControl().setLookAt(target, 30.0f, 30.0f);
            if (cooldown > 0) cooldown--;
            if (retreatTicks > 0) {
                retreatTicks--;
                Vec3 away = position().subtract(target.position()).normalize();
                getNavigation().moveTo(getX() + away.x * 6, getY() + 1.5, getZ() + away.z * 6, 1.35);
                return;
            }

            double distance = distanceToSqr(target);
            if (distance > 3.2) {
                if (tickCount % 8 == 0) {
                    double jitterX = (getRandom().nextDouble() - 0.5) * 1.8;
                    double jitterY = (getRandom().nextDouble() - 0.5) * 1.2;
                    double jitterZ = (getRandom().nextDouble() - 0.5) * 1.8;
                    getNavigation().moveTo(target.getX() + jitterX, target.getY() + jitterY,
                            target.getZ() + jitterZ, 1.2);
                }
            } else if (cooldown == 0 && level() instanceof ServerLevel serverLevel) {
                doHurtTarget(serverLevel, target);
                cooldown = 38;
                retreatTicks = 12;
            }
        }
    }
}
