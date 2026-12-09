
package com.blockswitcher;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ReplacementManager {

    private static final List<BlockReplacement> REPLACEMENTS =
            new ArrayList<>();

    private ReplacementManager() {
    }

    public static void add(String source, String target) {
        removeBySource(source);
        REPLACEMENTS.add(new BlockReplacement(source, target));
    }

    public static void remove(BlockReplacement replacement) {
        REPLACEMENTS.remove(replacement);
    }

    public static void removeBySource(String source) {
        REPLACEMENTS.removeIf(
            replacement -> replacement.getSourceBlock().equals(source)
        );
    }

    public static List<BlockReplacement> getAll() {
        return Collections.unmodifiableList(REPLACEMENTS);
    }

    public static void clear() {
        REPLACEMENTS.clear();
    }
}
