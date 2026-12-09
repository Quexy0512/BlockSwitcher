
package com.blockswitcher;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SpawnerScreen extends Screen {

    public SpawnerScreen() {
        super(Component.literal("Spawner"));
    }

    @Override
    public void extractRenderState(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta
    ) {
        int x = width / 2 - 110;
        int y = height / 2 - 80;

        graphics.fill(0, 0, width, height, 0xB0000000);

        graphics.fill(x, y, x + 220, y + 160, 0xFF171923);
        graphics.fill(x, y, x + 220, y + 3, 0xFFB36BFF);

        graphics.text(font, "SPAWNER",
                x + 87, y + 12, 0xFFFFFFFF, false);

        graphics.fill(x + 15, y + 35, x + 205, y + 75, 0xFF303448);

        graphics.text(font, "Mob: Zombie",
                x + 25, y + 48, 0xFF55FF55, false);

        graphics.fill(x + 15, y + 85, x + 205, y + 115, 0xFF303448);

        graphics.text(font, "Level: 1",
                x + 25, y + 96, 0xFFFFFFFF, false);

        graphics.text(font, "Menge: 0",
                x + 25, y + 125, 0xFFFFCC55, false);

        graphics.text(font, "BlockSwitcher",
                x + 75, y + 145, 0xFFAAAAAA, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
