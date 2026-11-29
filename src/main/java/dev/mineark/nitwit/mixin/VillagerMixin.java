package dev.mineark.nitwit.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerData;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Villager.class)
public abstract class VillagerMixin {
    @org.spongepowered.asm.mixin.Unique
    private boolean nitwitOnly$lockedAsNitwit;

    @Inject(method = "finalizeSpawn", at = @At("RETURN"))
    private void nitwitOnly$setNaturalSpawnsToNitwit(
            ServerLevelAccessor level,
            DifficultyInstance difficulty,
            EntitySpawnReason spawnReason,
            SpawnGroupData spawnData,
            CallbackInfoReturnable<SpawnGroupData> callback) {
        if (spawnReason == EntitySpawnReason.NATURAL
                || spawnReason == EntitySpawnReason.STRUCTURE
                || spawnReason == EntitySpawnReason.CHUNK_GENERATION) {
            setNitwitProfession(level);
        }
    }

    @Inject(method = "finalizeSpawn", at = @At("HEAD"))
    private void nitwitOnly$setBredSpawnToNitwit(
            ServerLevelAccessor level,
            DifficultyInstance difficulty,
            EntitySpawnReason spawnReason,
            SpawnGroupData spawnData,
            CallbackInfoReturnable<SpawnGroupData> callback) {
        if (spawnReason == EntitySpawnReason.BREEDING) {
            setNitwitProfession(level);
        }
    }

    @org.spongepowered.asm.mixin.injection.ModifyVariable(
            method = "setVillagerData",
            at = @At("HEAD"),
            argsOnly = true)
    private VillagerData nitwitOnly$preventProfessionChanges(VillagerData data) {
        if (nitwitOnly$lockedAsNitwit) {
            return data.withProfession(
                    ((Villager) (Object) this).level().registryAccess(), VillagerProfession.NITWIT);
        }
        return data;
    }

    @Inject(method = "getBreedOffspring", at = @At("RETURN"))
    private void nitwitOnly$setBredVillagerToNitwit(
            ServerLevel level,
            AgeableMob partner,
            CallbackInfoReturnable<Villager> callback) {
        Villager child = callback.getReturnValue();
        if (child != null) {
            child.setVillagerData(child.getVillagerData().withProfession(
                    level.registryAccess(), VillagerProfession.NITWIT));
        }
    }

    private void setNitwitProfession(ServerLevelAccessor level) {
        Villager villager = (Villager) (Object) this;
        nitwitOnly$lockedAsNitwit = true;
        VillagerData data = villager.getVillagerData();
        villager.setVillagerData(data.withProfession(
                level.registryAccess(), VillagerProfession.NITWIT));
    }

}
