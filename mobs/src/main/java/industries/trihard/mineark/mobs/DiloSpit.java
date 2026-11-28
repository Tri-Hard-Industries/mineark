package industries.trihard.mineark.mobs;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.LlamaSpit;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

/** Llama-style spit projectile that also carries the Dilo's short-lived venom effects. */
public final class DiloSpit extends LlamaSpit {
    public DiloSpit(EntityType<? extends LlamaSpit> type, Level level) {
        super(type, level);
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        Entity entity = hit.getEntity();
        if (level() instanceof ServerLevel && entity instanceof LivingEntity living && entity != getOwner()) {
            living.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 100), getOwner());
            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 0), getOwner());
        }
        super.onHitEntity(hit);
    }
}
