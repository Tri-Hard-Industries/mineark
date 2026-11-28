package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Rideable, horse-behavior Parasaurolophus prototype. */
public final class ParasaurolophusEntity extends Horse {
    public ParasaurolophusEntity(EntityType<? extends Horse> type, Level level) {
        super(type, level);
    }

    public static net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder createAttributes() {
        return Horse.createBaseHorseAttributes()
                .add(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH, 36.0)
                .add(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED, 0.22)
                .add(net.minecraft.world.entity.ai.attributes.Attributes.JUMP_STRENGTH, 0.55);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new AvoidEntityGoal<>(this,
                net.minecraft.world.entity.animal.wolf.Wolf.class, 8.0f, 1.0, 1.35));
    }

    @Override
    public EntityDimensions getDefaultDimensions(net.minecraft.world.entity.Pose pose) {
        return isBaby() ? EntityDimensions.scalable(0.7f, 1.8f) : EntityDimensions.scalable(1.5f, 4.0f);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(Items.CARROT);
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!isTamed() && (held.is(Items.CARROT) || held.is(Items.WHEAT))) {
            return InteractionResult.PASS;
        }
        if (isTamed() && !isBaby() && held.is(Items.WHEAT)) {
            if (level().isClientSide()) return InteractionResult.SUCCESS;
            if (getHealth() < getMaxHealth()) {
                held.consume(1, player);
                heal(3.0f);
            }
            return InteractionResult.SUCCESS;
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean canMate(Animal other) {
        return other instanceof ParasaurolophusEntity parasaur && isTamed() && parasaur.isTamed() && super.canMate(other);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.PARASAUROLOPHUS.create(level, EntitySpawnReason.BREEDING);
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel level, Animal partner) {
        if (!(partner instanceof ParasaurolophusEntity)) return;
        AgeableMob hatchling = getBreedOffspring(level, partner);
        if (hatchling == null) return;
        hatchling.setBaby(true);
        super.finalizeSpawnChildFromBreeding(level, partner, hatchling);
        DinoEggs.place(level, blockPosition(), MobsMod.PARASAUROLOPHUS_EGG_BLOCK, MobsMod.PARASAUROLOPHUS_EGG_ITEM);
    }

    @Override
    protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dimensions, float scale) {
        return new Vec3(0, 2.4, 0);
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
