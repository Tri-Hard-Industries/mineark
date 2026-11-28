package industries.trihard.mineark.clean.mixin;

import net.minecraft.world.level.portal.PortalShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = PortalShape.class, remap = false)
public abstract class PortalShapeMixin {
    @Inject(method = "createPortalBlocks", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$preventNetherPortalCreation(CallbackInfo callback) {
        callback.cancel();
    }
}
