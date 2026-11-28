package industries.trihard.mineark.clean.mixin;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementTree;
import net.minecraft.resources.Identifier;
import net.minecraft.server.ServerAdvancementManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(value = ServerAdvancementManager.class, remap = false)
public abstract class ServerAdvancementManagerMixin {
    @Shadow @Final @Mutable private Map<Identifier, AdvancementHolder> advancements;
    @Shadow @Final @Mutable private AdvancementTree tree;

    @Inject(method = "<init>", at = @At("RETURN"), remap = false)
    private void mineark$clearAdvancements(CallbackInfo callback) {
        advancements.clear();
        tree.clear();
    }

    @Inject(method = "getAllAdvancements", at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$hideAdvancements(CallbackInfoReturnable<java.util.Collection<AdvancementHolder>> callback) {
        callback.setReturnValue(java.util.List.of());
    }

    @Inject(method = "get(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/advancements/AdvancementHolder;",
            at = @At("HEAD"), cancellable = true, remap = false)
    private void mineark$disableAdvancementLookup(Identifier id, CallbackInfoReturnable<AdvancementHolder> callback) {
        callback.setReturnValue(null);
    }
}
