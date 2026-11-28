package industries.trihard.mineark.clean.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.TeleportTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Entity.class, remap = false)
public abstract class EntityPortalTeleportMixin {
    @Inject(method = "teleportToPortalDestination", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$blockVanillaDimensionTravel(
            ServerLevel target,
            TeleportTransition transition,
            CallbackInfo callback
    ) {
        Entity entity = (Entity) (Object) this;
        boolean leavesOverworld = !entity.level().dimension().equals(Level.OVERWORLD);
        boolean entersNonOverworld = !target.dimension().equals(Level.OVERWORLD);

        if (leavesOverworld || entersNonOverworld) {
            callback.cancel();
        }
    }
}
