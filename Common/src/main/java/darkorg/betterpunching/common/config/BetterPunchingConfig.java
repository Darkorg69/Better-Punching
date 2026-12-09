package darkorg.betterpunching.common.config;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.lightconfig.common.LightConfig;
import darkorg.lightconfig.common.api.ConfigBuilder;
import darkorg.lightconfig.common.api.ConfigRegistry;
import darkorg.lightconfig.common.api.ModConfig;
import darkorg.lightconfig.common.impl.value.BooleanValue;
import darkorg.lightconfig.common.impl.value.FloatValue;
import darkorg.lightconfig.common.impl.value.IntValue;
import darkorg.lightconfig.common.impl.value.ListStringValue;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

public final class BetterPunchingConfig {
    public static final Effects EFFECTS;
    public static final Gameplay GAMEPLAY;
    public static final BlockOverrides BLOCK_CHECKS;
    public static final ToolOverrides TOOL_OVERRIDES;
    private static final ModConfig EFFECT_SPEC;
    private static final ModConfig GAMEPLAY_SPEC;
    private static final ModConfig BLOCK_CHECKS_SPEC;
    private static final ModConfig TOOL_OVERRIDES_SPEC;

    static {
        final Pair<Gameplay, ModConfig> gameplay = ConfigRegistry.configureServer(BetterPunching.MOD_ID, "gameplay", Gameplay::new);
        GAMEPLAY = gameplay.getLeft();
        GAMEPLAY_SPEC = gameplay.getRight();
        final Pair<Effects, ModConfig> effects = ConfigRegistry.configureServer(BetterPunching.MOD_ID, "effects", Effects::new);
        EFFECTS = effects.getLeft();
        EFFECT_SPEC = effects.getRight();
        final Pair<BlockOverrides, ModConfig> blockChecks = ConfigRegistry.configureServer(BetterPunching.MOD_ID, "block-overrides", BlockOverrides::new);
        BLOCK_CHECKS = blockChecks.getLeft();
        BLOCK_CHECKS_SPEC = blockChecks.getRight();
        final Pair<ToolOverrides, ModConfig> toolOverrides = ConfigRegistry.configureServer(BetterPunching.MOD_ID, "tool-overrides", ToolOverrides::new);
        TOOL_OVERRIDES = toolOverrides.getLeft();
        TOOL_OVERRIDES_SPEC = toolOverrides.getRight();
    }

    public static void registerAll() {
        LightConfig.register(EFFECT_SPEC);
        LightConfig.register(GAMEPLAY_SPEC);
        LightConfig.register(BLOCK_CHECKS_SPEC);
        LightConfig.register(TOOL_OVERRIDES_SPEC);
    }

    public static final class Effects {
        public final BooleanValue splinterFromWood;
        public final BooleanValue splinterFromCactus;
        public final IntValue splinterDuration;
        public final FloatValue splinterDamage;
        public final BooleanValue bleedingEffect;
        public final IntValue bleedingDuration;
        public final FloatValue bleedingDamage;
        public final BooleanValue weaknessEffect;
        public final IntValue weaknessDuration;
        public final BooleanValue miningFatigueEffect;
        public final IntValue miningFatigueDuration;


        public Effects(ConfigBuilder pBuilder) {
            this.splinterFromWood = pBuilder.define("splinterFromWood", true, "Apply Splinter while punching wood");
            this.splinterFromCactus = pBuilder.define("splinterFromCactus", true, "Apply Splinter while punching cactus");
            this.splinterDuration = pBuilder.defineInRange("splinterDuration", 10, 0, 1000000, "Splinter duration in seconds");
            this.splinterDamage = pBuilder.defineInRange("splinterDamage", 1.0F, 0.0F, 100.0F, "Damage per Splinter effect tick");
            this.bleedingEffect = pBuilder.define("bleedingEffect", true, "Apply Bleeding when breaking glass bare-handed");
            this.bleedingDuration = pBuilder.defineInRange("bleedingDuration", 10, 2, 1000000, "Bleeding duration in seconds");
            this.bleedingDamage = pBuilder.defineInRange("bleedingDamage", 1.0F, 0.0F, 100.0F, "Damage per Bleeding effect tick");
            this.weaknessEffect = pBuilder.define("weaknessEffect", true, "Apply Weakness while punching a block that requires a correct tool");
            this.weaknessDuration = pBuilder.defineInRange("weaknessDuration", 10, 0, 1000000, "Weakness duration in seconds");
            this.miningFatigueEffect = pBuilder.define("miningFatigueEffect", true, "Apply Mining Fatigue while punching a block that requires a correct tool");
            this.miningFatigueDuration = pBuilder.defineInRange("miningFatigueDuration", 10, 0, 1000000, "Mining Fatigue duration in seconds.");
        }
    }

    public static final class Gameplay {
        public final BooleanValue disablePunchingWood;
        public final BooleanValue disablePunchingCactus;
        public final BooleanValue enableWoodPunchDamage;
        public final FloatValue woodPunchDamage;
        public final BooleanValue enableCactusPunchDamage;
        public final FloatValue cactusPunchDamage;
        public final BooleanValue enableGlassBreakDamage;
        public final FloatValue glassBreakDamage;
        public final BooleanValue enableInvalidPunchDamage;
        public final BooleanValue fragileGlass;
        public final FloatValue invalidPunchDamage;
        public final BooleanValue fireFromBlocks;
        public final IntValue fireDurationBlock;
        public final BooleanValue fireFromFluids;
        public final IntValue fireDurationFluid;

        public Gameplay(ConfigBuilder pBuilder) {
            this.disablePunchingWood = pBuilder.define("woodRequiresCorrectTool", true, "Define if wood requires a correct tool");
            this.disablePunchingCactus = pBuilder.define("disablePunchingCactus", true, "Prevents breaking cactus bare-handed unless sneaking");
            this.enableWoodPunchDamage = pBuilder.define("enableWoodPunchDamage", true, "Deal damage while punching wood bare-handed");
            this.woodPunchDamage = pBuilder.defineInRange("woodPunchDamage", 1.0F, 0.0F, 100.0F, "Damage dealt while punching wood bare-handed");
            this.enableCactusPunchDamage = pBuilder.define("enableCactusPunchDamage", true, "Deal damage while punching cactus bare-handed");
            this.cactusPunchDamage = pBuilder.defineInRange("cactusPunchDamage", 1.0F, 0.0F, 100.0F, "Damage dealt while punching cactus bare-handed");
            this.enableGlassBreakDamage = pBuilder.define("enableGlassBreakDamage", true, "Deal damage when breaking glass bare-handed");
            this.glassBreakDamage = pBuilder.defineInRange("glassBreakDamage", 1.0F, 0.0F, 100.0F, "Damage dealt when breaking glass bare-handed");
            this.enableInvalidPunchDamage = pBuilder.define("enableInvalidPunchDamage", true, "Deal damage when punching a block that requires a correct tool");
            this.invalidPunchDamage = pBuilder.defineInRange("invalidPunchDamage", 2.0F, 0.0F, 100.0F, "Damage dealt while punching a block that requires a correct tool");
            this.fragileGlass = pBuilder.define("fragileGlass", true, "Define if glass breaks (shatters) instantly");
            this.fireFromBlocks = pBuilder.define("fireFromBlocks", true, "Set the player on fire when bare-hand punching a hot block");
            this.fireFromFluids = pBuilder.define("fireFromFluids", true, "Set the player on fire when punching through a hot fluid");
            this.fireDurationBlock = pBuilder.defineInRange("fireDurationBlock", 3, 0, 1000000, "Fire duration in seconds (block)");
            this.fireDurationFluid = pBuilder.defineInRange("fireDurationFluid", 5, 0, 1000000, "Fire duration in seconds (fluid)");
        }
    }

    public static final class ToolOverrides {
        public final ListStringValue requiresCorrectTool;
        public final ListStringValue hasNoCorrectTool;

        public ToolOverrides(ConfigBuilder pBuilder) {
            this.requiresCorrectTool = pBuilder.defineList("requiresCorrectTool", ConfigDefaults.REQUIRES_CORRECT_TOOL, "Define blocks to require a correct tool. Accepts block IDs and #tags.");
            this.hasNoCorrectTool = pBuilder.defineList("hasNoCorrectTool", ConfigDefaults.HAS_NO_CORRECT_TOOL, "Define blocks to NOT require a correct tool. Accepts block IDs and #tags.");
        }
    }

    public static final class BlockOverrides {
        public final ListStringValue woodWhitelist;
        public final ListStringValue woodBlacklist;
        public final ListStringValue cactusWhitelist;
        public final ListStringValue cactusBlacklist;
        public final ListStringValue glassWhitelist;
        public final ListStringValue glassBlacklist;
        public final ListStringValue hotBlocks;
        public final ListStringValue hotFluids;

        public BlockOverrides(ConfigBuilder pBuilder) {
            this.woodWhitelist = pBuilder.defineList("woodWhitelist", List.of(), "Define blocks treated as wood. Accepts: block_id || #block_tag");
            this.woodBlacklist = pBuilder.defineList("woodBlacklist", List.of(), "Define blocks NOT treated as wood. Accepts: block_id || #block_tag");
            this.cactusWhitelist = pBuilder.defineList("cactusWhitelist", List.of(), "Define blocks treated as cactus. Accepts: block_id || #block_tag");
            this.cactusBlacklist = pBuilder.defineList("cactusBlacklist", List.of(), "Define blocks NOT treated as cactus. Accepts: block_id || #block_tag");
            this.glassWhitelist = pBuilder.defineList("glassWhitelist", List.of(), "Define blocks treated as glass. Accepts: block_id || #block_tag");
            this.glassBlacklist = pBuilder.defineList("glassBlacklist", List.of(), "Define blocks NOT treated as glass. Accepts: block_id || #block_tag");
            this.hotBlocks = pBuilder.defineList("hotBlocks", ConfigDefaults.HOT_BLOCKS, "Define hot blocks. Accepts: block_id");
            this.hotFluids = pBuilder.defineList("hotFluids", ConfigDefaults.HOT_FLUIDS, "Define hot fluids. Accepts: fluid_id");
        }
    }
}
