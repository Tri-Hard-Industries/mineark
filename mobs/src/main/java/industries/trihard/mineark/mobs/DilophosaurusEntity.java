package industries.trihard.mineark.mobs;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Early Dilophosaurus prototype, reusing the wolf's taming, command, and defense behavior. */
public final class DilophosaurusEntity extends Wolf implements RangedAttackMob {
    public DilophosaurusEntity(EntityType<? extends Wolf> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createAnimalAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.30)
                .add(Attributes.MAX_HEALTH, 24.0)
                .add(Attributes.ATTACK_DAMAGE, 5.0);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return isBaby()
                ? EntityDimensions.scalable(0.52f, 1.27f)
                : EntityDimensions.scalable(0.95f, 2.30f);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(4, new DiloRangedAttackGoal(this));
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<Player>(
                this, Player.class, 10, true, false,
                (entity, serverLevel) -> !this.isTame()
                        && entity instanceof Player player
                        && !player.isCreative()
                        && !player.isSpectator()));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<DodoEntity>(
                this, DodoEntity.class, 10, true, false,
                (dodo, serverLevel) -> !this.isTame() && dodo.isAlive()));
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (!isRawMeat(held)) {
            // The inherited wolf would tame from bones; the Dilo requires raw meat instead.
            if (!isTame() && held.is(Items.BONE)) {
                return InteractionResult.PASS;
            }
            return super.mobInteract(player, hand);
        }

        if (!isTame()) {
            // Keep the wolf's one-in-three tame chance, but require the Dilo to be below 20% health.
            if (getHealth() >= getMaxHealth() * 0.20f) {
                return InteractionResult.PASS;
            }
            if (level().isClientSide()) {
                return InteractionResult.SUCCESS;
            }

            held.consume(1, player);
            if (getRandom().nextInt(3) == 0) {
                tame(player);
                setOrderedToSit(true);
                getNavigation().stop();
                setTarget(null);
                level().broadcastEntityEvent(this, (byte) 7);
            } else {
                level().broadcastEntityEvent(this, (byte) 6);
            }
            return InteractionResult.SUCCESS;
        }

        // Wolf interaction supplies healing, owner commands, and the love state for breeding.
        return super.mobInteract(player, hand);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return isRawMeat(stack);
    }

    private static boolean isRawMeat(ItemStack stack) {
        return stack.is(Items.BEEF)
                || stack.is(Items.PORKCHOP)
                || stack.is(Items.MUTTON)
                || stack.is(Items.CHICKEN)
                || stack.is(Items.RABBIT)
                || stack.is(Items.COD)
                || stack.is(Items.SALMON)
                || stack.is(Items.ROTTEN_FLESH);
    }

    @Override
    public boolean canMate(Animal other) {
        return other instanceof DilophosaurusEntity && super.canMate(other);
    }

    @Override
    public DilophosaurusEntity getBreedOffspring(ServerLevel level, AgeableMob partner) {
        return MobsMod.DILO.create(level, EntitySpawnReason.BREEDING);
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel level, Animal partner) {
        if (!(partner instanceof DilophosaurusEntity)) {
            return;
        }
        DilophosaurusEntity hatchling = getBreedOffspring(level, partner);
        if (hatchling == null) {
            return;
        }
        hatchling.setBaby(true);
        super.finalizeSpawnChildFromBreeding(level, partner, hatchling);

        BlockPos eggPos = blockPosition();
        for (int i = 0; i < 3 && !level.getBlockState(eggPos).canBeReplaced(); i++) {
            eggPos = eggPos.above();
        }
        if (level.getBlockState(eggPos).canBeReplaced()) {
            level.setBlock(eggPos, MobsMod.DILO_EGG_BLOCK.defaultBlockState(), 3);
        } else {
            Block.popResource(level, eggPos, new ItemStack(MobsMod.DILO_EGG_ITEM));
        }
    }

    @Override
    public void performRangedAttack(net.minecraft.world.entity.LivingEntity target, float distanceFactor) {
        if (!(level() instanceof ServerLevel serverLevel)) {
            return;
        }

        DiloSpit spit = new DiloSpit(MobsMod.DILO_SPIT, level());
        spit.setOwner(this);
        spit.setPos(getX(), getEyeY() - 0.15, getZ());
        double dx = target.getX() - getX();
        double dy = target.getY(0.35) - spit.getY();
        double dz = target.getZ() - getZ();
        spit.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.12, dz, 1.6f, 6.0f);
        serverLevel.addFreshEntity(spit);
        playSound(SoundEvents.LLAMA_SPIT, 1.0f, 0.85f + getRandom().nextFloat() * 0.3f);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.RAVAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.RAVAGER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.RAVAGER_DEATH;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        playSound(SoundEvents.RAVAGER_STEP, 0.18f, 0.8f);
    }

    private static final class DiloRangedAttackGoal extends RangedAttackGoal {
        private final DilophosaurusEntity dilo;

        private DiloRangedAttackGoal(DilophosaurusEntity dilo) {
            super(dilo, 1.0, 35, 20, 12.0f);
            this.dilo = dilo;
        }

        private boolean inSpitRange() {
            var target = dilo.getTarget();
            if (target == null || !target.isAlive() || dilo.isOrderedToSit()) {
                return false;
            }
            double distance = dilo.distanceToSqr(target);
            return distance > 20.25 && distance <= 144.0;
        }

        @Override
        public boolean canUse() {
            return inSpitRange() && super.canUse();
        }

        @Override
        public boolean canContinueToUse() {
            return inSpitRange() && super.canContinueToUse();
        }
    }
}
