package industries.trihard.mineark.clean;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;

public final class ForbiddenVanillaContent {
    private static final Set<String> DIMENSION_MARKERS = Set.of(
            "nether", "crimson", "warped", "soul_soil", "soul_sand", "basalt", "blackstone", "glowstone",
            "magma", "quartz", "shroomlight", "ancient_debris", "netherite", "crying_obsidian", "respawn_anchor",
            "lodestone", "blaze", "ghast", "hoglin", "piglin", "strider", "wither_skeleton",
            "weeping_vines", "twisting_vines", "end_", "ender_eye", "ender_pearl", "chorus",
            "purpur", "shulker", "dragon", "elytra"
    );

    private static final Set<String> MOB_BLOCKS = Set.of(
            "bee_nest", "beehive", "bone_block", "frogspawn", "honey_block", "honeycomb_block",
            "calibrated_sculk_sensor", "creaking_heart", "sculk", "sculk_catalyst", "sculk_sensor", "sculk_shrieker", "sculk_vein", "slime_block", "sniffer_egg", "spawner",
            "trial_spawner", "ominous_spawner", "monster_spawner", "turtle_egg", "wither_rose"
    );

    private static final Set<String> MOB_ITEM_MARKERS = Set.of(
            "armadillo_scute", "blaze_rod", "blaze_powder",
            "breeze_rod", "carrot_on_a_stick", "cooked_cod", "cooked_salmon", "dragon_breath",
            "egg", "feather", "fermented_spider_eye", "ghast_tear", "glow_ink_sac", "ink_sac",
            "leather", "magma_cream", "nautilus_shell",
            "phantom_membrane", "pufferfish", "rabbit", "rabbit_foot", "rabbit_hide", "rotten_flesh",
            "scute", "shulker_shell", "slime_ball", "spider_eye", "string", "tropical_fish",
            "turtle_scute", "wind_charge", "wither_skeleton_skull", "ominous_bottle", "trial_key",
            "ominous_trial_key", "goat_horn", "honey_bottle", "honeycomb", "echo_shard", "heart_of_the_sea",
            "saddle", "mace", "trident", "sulfur_cube_bucket"
    );

    private static volatile Set<Block> disabledBlocks = Set.of();
    private static volatile Set<Item> disabledItems = Set.of();
    private static volatile boolean initialized;

    private ForbiddenVanillaContent() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        Set<Block> blocks = new HashSet<>();
        blocks.addAll(Blocks.COPPER_GOLEM_STATUE.asList());
        for (Block block : BuiltInRegistries.BLOCK) {
            if (isDisabledBlockPath(BuiltInRegistries.BLOCK.getKey(block).getNamespace(),
                    BuiltInRegistries.BLOCK.getKey(block).getPath())) {
                blocks.add(block);
            }
        }

        Set<Item> items = new HashSet<>();
        for (Item item : BuiltInRegistries.ITEM) {
            String namespace = BuiltInRegistries.ITEM.getKey(item).getNamespace();
            String path = BuiltInRegistries.ITEM.getKey(item).getPath();
            if (isDisabledItemPath(namespace, path)
                    || item instanceof BlockItem blockItem && blocks.contains(blockItem.getBlock())) {
                items.add(item);
            }
        }

        disabledBlocks = Set.copyOf(blocks);
        disabledItems = Set.copyOf(items);
        initialized = true;
    }

    public static boolean isDisabledBlock(Block block) {
        if (initialized) {
            return disabledBlocks.contains(block);
        }

        if (Blocks.COPPER_GOLEM_STATUE.asList().contains(block)) {
            return true;
        }

        var id = BuiltInRegistries.BLOCK.getKey(block);
        return isDisabledBlockPath(id.getNamespace(), id.getPath());
    }

    public static boolean isDisabledItem(Item item) {
        if (initialized) {
            return disabledItems.contains(item);
        }

        var id = BuiltInRegistries.ITEM.getKey(item);
        return isDisabledItemPath(id.getNamespace(), id.getPath())
                || item instanceof BlockItem blockItem && isDisabledBlock(blockItem.getBlock());
    }

    private static boolean isDisabledBlockPath(String namespace, String path) {
        return namespace.equals("minecraft")
                && (hasDimensionMarker(path) || isMobBlockPath(path) || isMobHeadOrSkull(path));
    }

    private static boolean isDisabledItemPath(String namespace, String path) {
        return namespace.equals("minecraft")
                && (hasDimensionMarker(path)
                || isMobBlockPath(path)
                || isMobHeadOrSkull(path)
                || isAdditionalForbiddenPath(path)
                || MOB_ITEM_MARKERS.contains(path)
                || isDisabledSpawnEgg(path)
                || path.endsWith("_harness")
                || path.endsWith("_horse_armor")
                || path.endsWith("_nautilus_armor")
                || isMobBucket(path));
    }

    private static boolean isMobBucket(String path) {
        return path.equals("axolotl_bucket") || path.equals("cod_bucket")
                || path.equals("pufferfish_bucket") || path.equals("salmon_bucket")
                || path.equals("tadpole_bucket") || path.equals("tropical_fish_bucket");
    }

    private static boolean isAdditionalForbiddenPath(String path) {
        return path.equals("heavy_core") || path.equals("vault")
                || path.equals("turtle_helmet") || path.equals("turtle_shell")
                || path.equals("resin_clump") || path.startsWith("resin_brick")
                || path.equals("resin_bricks") || path.equals("chiseled_resin_bricks")
                || path.startsWith("copper_golem") || path.contains("copper_golem_statue");
    }

    private static boolean isMobHeadOrSkull(String path) {
        return path.equals("player_head") || path.equals("player_wall_head")
                || path.equals("zombie_head") || path.equals("zombie_wall_head")
                || path.equals("piglin_head") || path.equals("piglin_wall_head")
                || path.endsWith("_head") && (path.contains("skeleton") || path.equals("creeper_head")
                || path.equals("dragon_head"))
                || path.endsWith("_wall_head") && (path.contains("skeleton") || path.equals("creeper_wall_head")
                || path.equals("dragon_wall_head"))
                || path.endsWith("_skull") && (path.contains("skeleton") || path.contains("wither"));
    }

    public static boolean isVanillaSpawnEgg(Item item) {
        var id = BuiltInRegistries.ITEM.getKey(item);
        return id.getNamespace().equals("minecraft") && isDisabledSpawnEgg(id.getPath());
    }

    private static boolean isDisabledSpawnEgg(String path) {
        return path.endsWith("_spawn_egg")
                && !path.equals("cat_spawn_egg")
                && !path.equals("wolf_spawn_egg");
    }

    public static void removeDisabledBlocksFromChunk(ChunkAccess chunk) {
        LevelChunkSection[] sections = chunk.getSections();
        BlockState air = Blocks.AIR.defaultBlockState();

        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            LevelChunkSection section = sections[sectionIndex];
            if (!section.maybeHas(state -> isDisabledBlock(state.getBlock()))) {
                continue;
            }

            int minY = chunk.getMinSectionY() + sectionIndex << 4;
            for (int y = 0; y < 16; y++) {
                for (int z = 0; z < 16; z++) {
                    for (int x = 0; x < 16; x++) {
                        BlockState state = section.getBlockState(x, y, z);
                        if (isDisabledBlock(state.getBlock())) {
                            chunk.setBlockState(new BlockPos(
                                    chunk.getPos().getMinBlockX() + x,
                                    minY + y,
                                    chunk.getPos().getMinBlockZ() + z
                            ), air, 0);
                        }
                    }
                }
            }
        }
    }

    private static boolean hasDimensionMarker(String path) {
        return DIMENSION_MARKERS.stream().anyMatch(path::contains)
                || path.equals("soul_torch") || path.equals("soul_lantern")
                || path.equals("soul_fire") || path.startsWith("soul_campfire");
    }

    private static boolean isMobBlockPath(String path) {
        return MOB_BLOCKS.contains(path)
                || isAdditionalForbiddenPath(path)
                || path.startsWith("infested_")
                || path.endsWith("_spawner")
                || path.endsWith("_egg");
    }
}
