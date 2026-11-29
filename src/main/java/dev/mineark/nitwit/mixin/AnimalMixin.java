package dev.mineark.nitwit.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Animal.class)
public abstract class AnimalMixin {
    @Inject(method = "finalizeSpawnChildFromBreeding", at = @At("HEAD"))
    private void nitwitOnly$makeBredBabyANitwit(
            ServerLevel level,
            Animal otherParent,
            AgeableMob child,
            CallbackInfo callback) {
        if (child instanceof Villager villager) {
            villager.setVillagerData(villager.getVillagerData().withProfession(
                    level.registryAccess(), VillagerProfession.NITWIT));
        }
    }
}
