package darkorg.betterpunching.common.config;

import darkorg.betterpunching.common.BetterPunching;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;
import org.apache.commons.lang3.tuple.Pair;

import static net.minecraftforge.common.ForgeConfigSpec.Builder;

public abstract class BetterPunchingConfig {
    public static final Gameplay GAMEPLAY;
    public static final ForgeConfigSpec GAMEPLAY_SPEC;
    public static final String GAMEPLAY_CONFIG_FILE_NAME = BetterPunching.MOD_ID + "-gameplay.toml";

    static {
        final Pair<Gameplay, ForgeConfigSpec> specPair = new Builder().configure(Gameplay::new);
        GAMEPLAY = specPair.getLeft();
        GAMEPLAY_SPEC = specPair.getRight();
    }

    public static class Gameplay {
        public final ConfigValue<Boolean> invalidPunchEnabled;
        public final ConfigValue<Boolean> punchWoodEnabled;
        public final ConfigValue<Boolean> punchGlassEnabled;
        public final ConfigValue<Boolean> punchCactusEnabled;

        public final ConfigValue<Double> invalidPunchDamage;
        public final ConfigValue<Double> splinterDamage;
        public final ConfigValue<Double> bleedingDamage;

        public final ConfigValue<Integer> splinterDuration;
        public final ConfigValue<Integer> bleedingDuration;
        public final ConfigValue<Integer> weaknessDuration;

        public final ConfigValue<Integer> splinterAmplifier;
        public final ConfigValue<Integer> bleedingAmplifier;
        public final ConfigValue<Integer> weaknessAmplifier;
        public final ConfigValue<Integer> miningFatigueAmplifier;
        public final ConfigValue<Integer> miningFatigueDuration;

        Gameplay(ForgeConfigSpec.Builder pBuilder) {
            pBuilder.push("Welcome to the Better Punching mod server configuration file");

            punchWoodEnabled = pBuilder.comment("Set to false to disable the ''Punching Wood'' feature.").define("punchWoodEnabled", true);
            punchGlassEnabled = pBuilder.comment("Set to false to disable the ''Punching Glass'' feature.").define("punchGlassEnabled", true);
            punchCactusEnabled = pBuilder.comment("Set to false to disable the ''Punching Cactus'' feature.").define("punchCactusEnabled", true);
            invalidPunchEnabled = pBuilder.comment("Set to false to disable the ''Invalid Punching'' feature.").define("invalidPunchEnabled", true);

            splinterDamage = pBuilder.comment("Set how much damage should the player take from the Splinter effect").defineInRange("splinterDamage", 1.0, 0.0, Float.MAX_VALUE);
            bleedingDamage = pBuilder.comment("Set how much damage should the player take from the Bleeding effect").defineInRange("bleedingDamage", 1.0, 0.0, Float.MAX_VALUE);
            invalidPunchDamage = pBuilder.comment("Set how much damage should the player take from punching the wrong block.").defineInRange("invalidPunchDamage", 1.0, 0.0, Float.MAX_VALUE);

            splinterDuration = pBuilder.comment("Set how long should the Splinter effect last in seconds").defineInRange("splinterDuration", 10, 0, 1000000);
            bleedingDuration = pBuilder.comment("Set how long should the Bleeding effect last in seconds").defineInRange("bleedingDuration", 10, 0, 1000000);
            weaknessDuration = pBuilder.comment("Set how long should the Weakness effect last in seconds").defineInRange("weaknessDuration", 10, 0, 1000000);
            miningFatigueDuration = pBuilder.comment("Set how long should the Mining Fatigue effect last in seconds").defineInRange("miningFatigueDuration", 10, 0, 1000000);

            splinterAmplifier = pBuilder.comment("Set the amplifier for the Splinter effect").defineInRange("splinterAmplifier", 0, 0, 255);
            bleedingAmplifier = pBuilder.comment("Set the amplifier for the Bleeding effect").defineInRange("bleedingAmplifier", 0, 0, 255);
            weaknessAmplifier = pBuilder.comment("Set the amplifier for the Weakness effect").defineInRange("weaknessAmplifier", 0, 0, 255);
            miningFatigueAmplifier = pBuilder.comment("Set the amplifier for the Mining Fatigue effect").defineInRange("miningFatigueAmplifier", 0, 0, 255);

            pBuilder.pop();
        }
    }
}