package industries.trihard.mineark.clean.mixin;

import industries.trihard.mineark.clean.CleanRules;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.level.entity.PersistentEntitySectionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PersistentEntitySectionManager.class, remap = false)
public abstract class PersistentEntitySectionManagerMixin {
    @Inject(method = "addNewEntity(Lnet/minecraft/world/level/entity/EntityAccess;)Z",
            at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$denyForbiddenEntityInsertion(
            EntityAccess entity,
            CallbackInfoReturnable<Boolean> callback
    ) {
        if (entity instanceof Entity minecraftEntity && CleanRules.isVanillaMob(minecraftEntity)) {
            callback.setReturnValue(false);
        }
    }
}
