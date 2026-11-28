package industries.trihard.mineark.mobs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

public final class MobsMod implements ModInitializer {
    public static final String MOD_ID = "mineark_mobs";
    public static EntityType<DodoEntity> DODO;
    public static Item DODO_SPAWN_EGG;
    public static EntityType<DilophosaurusEntity> DILO;
    public static EntityType<DiloSpit> DILO_SPIT;
    public static Item DILO_SPAWN_EGG;
    public static Block DILO_EGG_BLOCK;
    public static Item DILO_EGG_ITEM;
    public static EntityType<MeganeuraEntity> MEGANEURA;
    public static Item MEGANEURA_SPAWN_EGG;
    public static EntityType<ParasaurolophusEntity> PARASAUROLOPHUS;
    public static Item PARASAUROLOPHUS_SPAWN_EGG;
    public static Block PARASAUROLOPHUS_EGG_BLOCK;
    public static Item PARASAUROLOPHUS_EGG_ITEM;
    public static EntityType<PteranodonEntity> PTERANODON;
    public static Item PTERANODON_SPAWN_EGG;
    public static Block PTERANODON_EGG_BLOCK;
    public static Item PTERANODON_EGG_ITEM;

    @Override
    public void onInitialize() {
        Identifier dodoId = Identifier.fromNamespaceAndPath(MOD_ID, "dodo");
        ResourceKey<EntityType<?>> dodoKey = ResourceKey.create(Registries.ENTITY_TYPE, dodoId);
        DODO = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                dodoKey,
                EntityType.Builder.of(DodoEntity::new, MobCategory.CREATURE)
                        .sized(1.6f, 1.63f)
                        .build(dodoKey)
        );

        Identifier diloId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo");
        ResourceKey<EntityType<?>> diloKey = ResourceKey.create(Registries.ENTITY_TYPE, diloId);
        DILO = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                diloKey,
                EntityType.Builder.of(DilophosaurusEntity::new, MobCategory.CREATURE)
                        .sized(0.95f, 2.30f)
                        .build(diloKey)
        );

        ResourceKey<EntityType<?>> meganeuraKey = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "meganeura"));
        MEGANEURA = Registry.register(BuiltInRegistries.ENTITY_TYPE, meganeuraKey,
                EntityType.Builder.of(MeganeuraEntity::new, MobCategory.MONSTER)
                        .sized(0.7f, 0.55f).clientTrackingRange(8).build(meganeuraKey));
        ResourceKey<EntityType<?>> parasaurKey = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "parasaurolophus"));
        PARASAUROLOPHUS = Registry.register(BuiltInRegistries.ENTITY_TYPE, parasaurKey,
                EntityType.Builder.of(ParasaurolophusEntity::new, MobCategory.CREATURE)
                        .sized(1.5f, 4.0f).clientTrackingRange(10).build(parasaurKey));
        ResourceKey<EntityType<?>> pteranodonKey = ResourceKey.create(Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MOD_ID, "pteranodon"));
        PTERANODON = Registry.register(BuiltInRegistries.ENTITY_TYPE, pteranodonKey,
                EntityType.Builder.of(PteranodonEntity::new, MobCategory.CREATURE)
                        .sized(1.4f, 2.5f).clientTrackingRange(10).build(pteranodonKey));

        Identifier spitId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_spit");
        ResourceKey<EntityType<?>> spitKey = ResourceKey.create(Registries.ENTITY_TYPE, spitId);
        DILO_SPIT = Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                spitKey,
                EntityType.Builder.of(DiloSpit::new, MobCategory.MISC)
                        .sized(0.25f, 0.25f)
                        .clientTrackingRange(4)
                        .updateInterval(10)
                        .build(spitKey)
        );

        Identifier diloEggBlockId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_egg");
        ResourceKey<Block> diloEggBlockKey = ResourceKey.create(Registries.BLOCK, diloEggBlockId);
        DILO_EGG_BLOCK = Registry.register(
                BuiltInRegistries.BLOCK,
                diloEggBlockKey,
                new DiloEggBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TURTLE_EGG).setId(diloEggBlockKey))
        );

        PARASAUROLOPHUS_EGG_BLOCK = registerEggBlock("parasaurolophus_egg", () -> PARASAUROLOPHUS);
        PTERANODON_EGG_BLOCK = registerEggBlock("pteranodon_egg", () -> PTERANODON);

        Identifier eggId = Identifier.fromNamespaceAndPath(MOD_ID, "dodo_spawn_egg");
        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, eggId);
        DODO_SPAWN_EGG = Registry.register(
                BuiltInRegistries.ITEM,
                eggKey,
                new SpawnEggItem(new Item.Properties().setId(eggKey).spawnEgg(DODO))
        );

        Identifier diloEggId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_egg");
        ResourceKey<Item> diloEggItemKey = ResourceKey.create(Registries.ITEM, diloEggId);
        DILO_EGG_ITEM = Registry.register(
                BuiltInRegistries.ITEM,
                diloEggItemKey,
                new BlockItem(DILO_EGG_BLOCK, new Item.Properties().setId(diloEggItemKey))
        );

        Identifier diloSpawnEggId = Identifier.fromNamespaceAndPath(MOD_ID, "dilo_spawn_egg");
        ResourceKey<Item> diloSpawnEggKey = ResourceKey.create(Registries.ITEM, diloSpawnEggId);
        DILO_SPAWN_EGG = Registry.register(
                BuiltInRegistries.ITEM,
                diloSpawnEggKey,
                new SpawnEggItem(new Item.Properties().setId(diloSpawnEggKey).spawnEgg(DILO))
        );
        MEGANEURA_SPAWN_EGG = registerSpawnEgg("meganeura_spawn_egg", MEGANEURA);
        PARASAUROLOPHUS_SPAWN_EGG = registerSpawnEgg("parasaurolophus_spawn_egg", PARASAUROLOPHUS);
        PTERANODON_SPAWN_EGG = registerSpawnEgg("pteranodon_spawn_egg", PTERANODON);
        PARASAUROLOPHUS_EGG_ITEM = registerBlockItem("parasaurolophus_egg", PARASAUROLOPHUS_EGG_BLOCK);
        PTERANODON_EGG_ITEM = registerBlockItem("pteranodon_egg", PTERANODON_EGG_BLOCK);

        FabricDefaultAttributeRegistry.register(DODO, Chicken.createAttributes());
        FabricDefaultAttributeRegistry.register(DILO, DilophosaurusEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MEGANEURA, MeganeuraEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PARASAUROLOPHUS, ParasaurolophusEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PTERANODON, PteranodonEntity.createAttributes());
        SpawnPlacements.register(
                DODO,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                MobCategory.CREATURE,
                DODO,
                8,
                2,
                4
        );
        SpawnPlacements.register(MEGANEURA, SpawnPlacementTypes.NO_RESTRICTIONS,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(PARASAUROLOPHUS, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(PTERANODON, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        SpawnPlacements.register(
                DILO,
                SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                Animal::checkAnimalSpawnRules
        );
        BiomeModifications.addSpawn(
                BiomeSelectors.foundInOverworld(),
                MobCategory.CREATURE,
                DILO,
                2,
                1,
                1
        );
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER, MEGANEURA, 3, 1, 2);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.CREATURE, PARASAUROLOPHUS, 4, 1, 3);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.CREATURE, PTERANODON, 2, 1, 2);

        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.world.item.CreativeModeTabs.SPAWN_EGGS)
                .register(output -> {
                    output.accept(DODO_SPAWN_EGG);
                    output.accept(DILO_SPAWN_EGG);
                    output.accept(MEGANEURA_SPAWN_EGG);
                    output.accept(PARASAUROLOPHUS_SPAWN_EGG);
                    output.accept(PTERANODON_SPAWN_EGG);
                });
        CreativeModeTabEvents.modifyOutputEvent(net.minecraft.world.item.CreativeModeTabs.NATURAL_BLOCKS)
                .register(output -> {
                    output.accept(DILO_EGG_ITEM);
                    output.accept(PARASAUROLOPHUS_EGG_ITEM);
                    output.accept(PTERANODON_EGG_ITEM);
                });
    }

    private static Block registerEggBlock(String name,
            java.util.function.Supplier<EntityType<? extends net.minecraft.world.entity.Mob>> hatchling) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, id);
        return Registry.register(BuiltInRegistries.BLOCK, key,
                new HatchableEggBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TURTLE_EGG).setId(key), hatchling));
    }

    private static Item registerSpawnEgg(String name, EntityType<?> type) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, key,
                new SpawnEggItem(new Item.Properties().setId(key).spawnEgg(type)));
    }

    private static Item registerBlockItem(String name, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, new Item.Properties().setId(key)));
    }
}
