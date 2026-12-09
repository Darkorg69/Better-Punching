package darkorg.betterpunching.common.config;

import java.util.List;

public final class ConfigDefaults {
    public static final List<String> REQUIRES_CORRECT_TOOL = List.of(
            "minecraft:infested_chiseled_stone_bricks",
            "minecraft:infested_cracked_stone_bricks",
            "minecraft:infested_mossy_stone_bricks",
            "minecraft:infested_stone",
            "minecraft:infested_stone_bricks",
            "minecraft:infested_cobblestone",
            "minecraft:infested_deepslate",
            "minecraft:piston",
            "minecraft:sticky_piston",
            "minecraft:pointed_dripstone",
            "minecraft:rail",
            "minecraft:detector_rail",
            "minecraft:activator_rail",
            "minecraft:powered_rail",
            "minecraft:conduit",
            "minecraft:beacon",
            "minecraft:ice",
            "minecraft:blue_ice",
            "minecraft:packed_ice",
            "minecraft:frosted_ice",
            "minecraft:amethyst_cluster",
            "minecraft:small_amethyst_bud",
            "minecraft:medium_amethyst_bud",
            "minecraft:large_amethyst_bud",
            "minecraft:muddy_mangrove_roots",
            "minecraft:packed_mud",
            "minecraft:campfire",
            "minecraft:soul_campfire",
            "minecraft:mushroom_stem",
            "minecraft:red_mushroom_block",
            "minecraft:brown_mushroom_block",
            "minecraft:reinforced_deepslate",
            "minecraft:tinted_glass"
    );

    public static final List<String> HAS_NO_CORRECT_TOOL = List.of(
            "minecraft:snow",
            "minecraft:cobweb",
            "minecraft:lantern",
            "minecraft:soul_lantern",
            "minecraft:brewing_stand",
            "minecraft:stone_pressure_plate",
            "minecraft:polished_blackstone_pressure_plate",
            "minecraft:light_weighted_pressure_plate",
            "minecraft:heavy_weighted_pressure_plate"
    );

    public static final List<String> HOT_BLOCKS = List.of(
            "minecraft:fire",
            "minecraft:soul_fire",
            "minecraft:campfire",
            "minecraft:soul_campfire",
            "minecraft:magma_block"
    );

    public static final List<String> HOT_FLUIDS = List.of(
            "minecraft:lava",
            "minecraft:flowing_lava"
    );
}
