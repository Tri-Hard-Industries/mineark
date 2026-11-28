package industries.trihard.mineark.clean.mixin;

import industries.trihard.mineark.clean.CleanRules;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EntityType.class, remap = false)
public abstract class EntityTypeMixin {
    @Inject(method = "create(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/EntitySpawnReason;)Lnet/minecraft/world/entity/Entity;",
            at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$denyVanillaLivingEntityCreation(
            Level level,
            EntitySpawnReason reason,
            CallbackInfoReturnable<Entity> callback
    ) {
        if (CleanRules.isForbiddenEntityType((EntityType<?>) (Object) this)) {
            callback.setReturnValue(null);
        }
    }
}
