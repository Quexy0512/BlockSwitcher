
package com.blockswitcher;

import net.minecraft.resources.ResourceLocation;
import java.util.ArrayList;
import java.util.List;

public class BlockReplacement {

    private static final List<BlockReplacement> REPLACEMENTS =
            new ArrayList<>();

    private final String sourceBlock;
    private final String targetBlock;
    private boolean fakeSpawnerGui;

    public BlockReplacement(String sourceBlock, String targetBlock) {
        this.sourceBlock = sourceBlock;
        this.targetBlock = targetBlock;
        this.fakeSpawnerGui = false;
    }

    public String getSourceBlock() {
        return sourceBlock;
    }

    public String getTargetBlock() {
        return targetBlock;
    }

    public boolean hasFakeSpawnerGui() {
        return fakeSpawnerGui;
    }

    public void setFakeSpawnerGui(boolean enabled) {
        this.fakeSpawnerGui = enabled;
    }

    public static void add(BlockReplacement replacement) {
        REPLACEMENTS.add(replacement);
    }

    public static void remove(BlockReplacement replacement) {
        REPLACEMENTS.remove(replacement);
    }

    public static List<BlockReplacement> getAll() {
        return REPLACEMENTS;
    }
}
