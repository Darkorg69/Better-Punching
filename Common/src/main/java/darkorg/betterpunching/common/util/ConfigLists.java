package darkorg.betterpunching.common.util;

import darkorg.betterpunching.common.BetterPunching;
import darkorg.lightconfig.common.impl.value.ListStringValue;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Matches config entries against blocks and parses registry-backed lists.
 * Results are cached per {@link ListStringValue}; LightConfig replaces the list instance on
 * reload/sync, so comparing the list identity invalidates the cache without a reload event.
 */
public final class ConfigLists {
    private static final Map<ListStringValue, Matcher> MATCHERS = new ConcurrentHashMap<>();
    private static final Map<ListStringValue, ParsedRegistry<?>> PARSED = new ConcurrentHashMap<>();

    public static boolean matches(ListStringValue pList, BlockState pState) {
        List<String> source = pList.get();
        Matcher matcher = MATCHERS.get(pList);
        if (matcher == null || matcher.source() != source) {
            matcher = Matcher.of(source);
            MATCHERS.put(pList, matcher);
        }
        return matcher.matches(pState);
    }

    @SuppressWarnings("unchecked")
    public static <T> Set<T> parseConfig(ListStringValue pConfig, Registry<T> pRegistry) {
        List<String> source = pConfig.get();
        ParsedRegistry<?> parsed = PARSED.get(pConfig);
        if (parsed == null || parsed.source() != source || parsed.registry() != pRegistry) {
            parsed = new ParsedRegistry<>(source, pRegistry, parseRegistryValues(source, pRegistry));
            PARSED.put(pConfig, parsed);
        }
        return (Set<T>) parsed.values();
    }

    private static <T> Set<T> parseRegistryValues(List<String> pValues, Registry<T> pRegistry) {
        Set<T> result = new HashSet<>();
        for (String pValue : pValues) {
            String raw = pValue == null ? "" : pValue.trim();
            ResourceLocation registryName = ResourceLocation.tryParse(raw);
            if (registryName == null) {
                BetterPunching.LOGGER.warn("Cannot parse malformed config value: [{}]", raw);
                continue;
            }

            T value = pRegistry.get(registryName);
            if (value == null) {
                BetterPunching.LOGGER.warn("Unknown registry entry in config: [{}]", raw);
                continue;
            }
            result.add(value);
        }
        return result;
    }

    private record Matcher(List<String> source, Set<ResourceLocation> ids, List<TagKey<Block>> tags) {
        static Matcher of(List<String> pValues) {
            Set<ResourceLocation> ids = new HashSet<>();
            List<TagKey<Block>> tags = new ArrayList<>();

            for (String rawEntry : pValues) {
                String entry = rawEntry == null ? "" : rawEntry.trim();
                if (entry.isEmpty()) {
                    continue;
                }

                if (entry.startsWith("#")) {
                    ResourceLocation tagId = ResourceLocation.tryParse(entry.substring(1));
                    if (tagId == null) {
                        BetterPunching.LOGGER.warn("Cannot parse malformed config tag: [{}]", rawEntry);
                    } else {
                        tags.add(TagKey.create(Registries.BLOCK, tagId));
                    }
                } else {
                    ResourceLocation entryId = ResourceLocation.tryParse(entry);
                    if (entryId == null) {
                        BetterPunching.LOGGER.warn("Cannot parse malformed config value: [{}]", rawEntry);
                    } else {
                        ids.add(entryId);
                    }
                }
            }

            return new Matcher(pValues, ids, tags);
        }

        boolean matches(BlockState pState) {
            if (ids.contains(BuiltInRegistries.BLOCK.getKey(pState.getBlock()))) {
                return true;
            }
            for (TagKey<Block> tag : tags) {
                if (pState.is(tag)) {
                    return true;
                }
            }
            return false;
        }
    }

    private record ParsedRegistry<T>(List<String> source, Registry<T> registry, Set<T> values) {
    }
}
