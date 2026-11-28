package industries.trihard.mineark.clean.mixin;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementTree;
import net.minecraft.server.ServerAdvancementManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ServerAdvancementManager.class, remap = false)
public abstract class ServerAdvancementManagerMixin {
    @Shadow @Final private AdvancementTree tree;

    @Inject(method = "<init>", at = @At("RETURN"), remap = false)
    private void mineark$clearAdvancementTree(CallbackInfo callback) {
        tree.clear();
    }

    @Inject(method = "getAllAdvancements", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$hideAdvancements(CallbackInfoReturnable<java.util.Collection<AdvancementHolder>> callback) {
        callback.setReturnValue(java.util.List.of());
    }
}
