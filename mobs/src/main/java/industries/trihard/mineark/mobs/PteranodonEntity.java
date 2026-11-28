package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Tameable, saddle-ridden Pteranodon prototype using horse inventory and rider controls. */
public final class PteranodonEntity extends Horse {
    private int flightTicks;
    private float flightHeading;

    public PteranodonEntity(EntityType<? extends Horse> type, Level level) {
        super(type, level);
    }

    public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createAttributes() {
        return Horse.createBaseHorseAttributes()
                .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 30.0)
                .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.28)
                .add(net.minecraft.world.entity.ai.attributes.Attributes.JUMP_STRENGTH, 0.65);
    }

    @Override
    public EntityDimensions getDefaultDimensions(net.minecraft.world.entity.Pose pose) {
        return isBaby() ? EntityDimensions.scalable(0.7f, 1.2f) : EntityDimensions.scalable(1.4f, 2.5f);
    }

    private static boolean isRawFish(ItemStack stack) {
        return stack.is(Items.COD) || stack.is(Items.SALMON)
                || stack.is(Items.TROPICAL_FISH) || stack.is(Items.PUFFERFISH);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return isRawFish(stack);
    }

    @Override
    public net.minecraft.world.InteractionResult mobInteract(Player player, net.minecraft.world.InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!isTamed() && isRawFish(held)) {
            if (getHealth() >= getMaxHealth() * 0.2f) return net.minecraft.world.InteractionResult.PASS;
            if (level().isClientSide()) return net.minecraft.world.InteractionResult.SUCCESS;
            held.consume(1, player);
            if (getRandom().nextInt(3) == 0) {
                tameWithName(player);
                getNavigation().stop();
                level().broadcastEntityEvent(this, (byte) 7);
            } else {
                level().broadcastEntityEvent(this, (byte) 6);
            }
            return net.minecraft.world.InteractionResult.SUCCESS;
        }
        if (isTamed() && !isBaby() && isRawFish(held)) {
            if (level().isClientSide()) return net.minecraft.world.InteractionResult.SUCCESS;
            if (getHealth() < getMaxHealth()) heal(3.0f);
            if (canFallInLove()) setInLove(player);
            held.consume(1, player);
            return net.minecraft.world.InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean canMate(Animal other) {
        return other instanceof PteranodonEntity pteranodon && isTamed()
                && pteranodon.isTamed() && super.canMate(other);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.PTERANODON.create(level, EntitySpawnReason.BREEDING);
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel level, Animal partner) {
        if (!(partner instanceof PteranodonEntity)) return;
        AgeableMob hatchling = getBreedOffspring(level, partner);
        if (hatchling == null) return;
        hatchling.setBaby(true);
        super.finalizeSpawnChildFromBreeding(level, partner, hatchling);
        DinoEggs.place(level, blockPosition(), MobsMod.PTERANODON_EGG_BLOCK, MobsMod.PTERANODON_EGG_ITEM);
    }

    @Override
    public boolean hurtServer(ServerLevel level, net.minecraft.world.damagesource.DamageSource source, float amount) {
        boolean hurt = super.hurtServer(level, source, amount);
        if (hurt && !isVehicle()) {
            flightHeading = source.getEntity() == null ? getYRot() : (float) Math.toDegrees(
                    Math.atan2(source.getEntity().getX() - getX(), getZ() - source.getEntity().getZ()));
            flightTicks = 100;
            setNoGravity(true);
            setDeltaMovement(getDeltaMovement().add(0, 0.38, 0));
        }
        return hurt;
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide()) return;
        boolean mountedAndSaddled = isVehicle() && getItemBySlot(net.minecraft.world.entity.EquipmentSlot.SADDLE).is(Items.SADDLE);
        if (mountedAndSaddled) {
            flightTicks = 0;
            return;
        }
        if (isVehicle() || isInWater()) {
            flightTicks = 0;
            setNoGravity(false);
            return;
        }
        if (onGround() && flightTicks == 0 && getRandom().nextInt(900) == 0) {
            flightHeading = getYRot();
            flightTicks = 95;
        }
        if (flightTicks == 0 && (onGround() || !isNoGravity())) {
            setNoGravity(false);
            return;
        }

        // Continue a descending glide until the feet actually touch terrain.
        getNavigation().stop();
        double climb = flightTicks > 68 ? 0.18 : flightTicks > 28 ? 0 : -0.14;
        if (flightTicks > 0) flightTicks--;
        if (onGround() && climb < 0) {
            flightTicks = 0;
            setNoGravity(false);
            return;
        }
        double heading = Math.toRadians(flightHeading);
        double dx = -Math.sin(heading);
        double dz = Math.cos(heading);
        if (!level().noCollision(this, getBoundingBox().move(dx * 1.4, 0, dz * 1.4))) {
            flightHeading += 12;
            climb = 0.16;
        }
        if (climb > 0 && !level().noCollision(this, getBoundingBox().move(0, 0.5, 0))) climb = 0;
        setYRot(flightHeading);
        yBodyRot = flightHeading;
        setNoGravity(true);
        setDeltaMovement(getDeltaMovement().lerp(new Vec3(dx * 0.38, climb, dz * 0.38), 0.32));
        fallDistance = 0;
    }

    @Override
    protected void tickRidden(Player rider, Vec3 input) {
        super.tickRidden(rider, input);
        if (!isLocalInstanceAuthoritative()) return;
        Vec3 look = rider.getLookAngle();
        double forward = Math.max(0, rider.zza);
        boolean launching = forward > 0 && look.y > 0.18;
        if (onGround() && !launching) {
            setNoGravity(false);
            return;
        }
        setNoGravity(true);
        fallDistance = 0;
        double lift = forward > 0 ? look.y * forward * 0.38 : -0.085;
        Vec3 target = new Vec3(look.x * forward * 0.54, lift, look.z * forward * 0.54);
        setDeltaMovement(getDeltaMovement().lerp(target, 0.34));
    }

    @Override
    protected void dropEquipment(ServerLevel level) {
        // Prototype follows the document's no-drops rule, including any equipped saddle.
    }

    @Override
    protected void dropAllDeathLoot(ServerLevel level, net.minecraft.world.damagesource.DamageSource source) {
        // The brief specifies no drops for this prototype.
    }
}
