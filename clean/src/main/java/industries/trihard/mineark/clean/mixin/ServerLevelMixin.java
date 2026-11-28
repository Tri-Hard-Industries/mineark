package industries.trihard.mineark.clean.mixin;

import industries.trihard.mineark.clean.CleanRules;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ServerLevel.class, remap = false)
public abstract class ServerLevelMixin {
    @Inject(method = "addEntity", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$blockVanillaMobs(Entity entity, CallbackInfoReturnable<Boolean> callback) {
        if (CleanRules.isVanillaMob(entity)) {
            callback.setReturnValue(false);
        }
    }
}
