package dev.mineark.nitwit.mixin;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Villager.class)
public abstract class VillagerMixin {
    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    private void nitwitOnly$setNaturalSpawnsToNitwit(
            ServerLevelAccessor level,
            DifficultyInstance difficulty,
            EntitySpawnReason spawnReason,
            SpawnGroupData spawnData,
            CallbackInfoReturnable<SpawnGroupData> callback) {
        if (spawnReason == EntitySpawnReason.NATURAL) {
            setNitwitData();
        }
    }

    @Inject(method = "getBreedOffspring", at = @At("RETURN"))
    private void nitwitOnly$setBredVillagerToNitwit(
            ServerLevel level,
            net.minecraft.world.entity.AgeableMob partner,
            CallbackInfoReturnable<Villager> callback) {
        Villager child = callback.getReturnValue();
        if (child != null) {
            VillagerData childData = child.getVillagerData();
            child.setVillagerData(childData.withProfession(
                    BuiltInRegistries.VILLAGER_PROFESSION.getOrThrow(VillagerProfession.NITWIT)));
        }
    }

    private void setNitwitData() {
        Villager villager = (Villager) (Object) this;
        VillagerData data = villager.getVillagerData();
        villager.setVillagerData(data.withProfession(
                BuiltInRegistries.VILLAGER_PROFESSION.getOrThrow(VillagerProfession.NITWIT)));
    }
}
