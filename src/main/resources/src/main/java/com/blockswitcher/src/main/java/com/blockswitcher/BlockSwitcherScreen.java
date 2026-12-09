
package com.blockswitcher;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class BlockSwitcherScreen extends Screen {

    public BlockSwitcherScreen() {
        super(Component.literal("BlockSwitcher"));
    }

    @Override
    public void extractRenderState(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta
    ) {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        int left = centerX - 140;
        int top = centerY - 100;

        // Hintergrund
        graphics.fill(0, 0, this.width, this.height, 0xC0000000);

        // Hauptfenster
        graphics.fill(left, top, left + 280, top + 200, 0xFF171923);

        // Rahmen
        graphics.fill(left, top, left + 280, top + 2, 0xFF9B59FF);
        graphics.fill(left, top + 198, left + 280, top + 200, 0xFF9B59FF);

        // Titel
        graphics.text(this.font, "BLOCK SWITCHER",
                left + 85, top + 15, 0xFFFFFFFF, false);

        // Status
        graphics.text(this.font, "STATUS: AUS",
                left + 20, top + 55, 0xFFFF5555, false);

        // Menübereiche
        graphics.fill(left + 15, top + 80, left + 265, top + 115, 0xFF292D3D);
        graphics.fill(left + 15, top + 125, left + 265, top + 160, 0xFF292D3D);

        graphics.text(this.font, "Block-Ersetzungen",
                left + 25, top + 93, 0xFFFFFFFF, false);

        graphics.text(this.font, "Neue Ersetzung erstellen",
                left + 25, top + 138, 0xFFBFA0FF, false);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
