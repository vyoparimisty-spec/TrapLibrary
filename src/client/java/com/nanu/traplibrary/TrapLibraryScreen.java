
package com.nanu.traplibrary;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class TrapLibraryScreen extends Screen {

    private int selected = 0;

    private final String[] names = {
        "Hidden Piston Door",
        "Redstone Puzzle",
        "Mob Challenge Room",
        "Water Maze",
        "Secret Vault"
    };

    private final String[][] details = {
        {
            "HIDDEN PISTON DOOR",
            "Materials: Stone, pistons, redstone",
            "Difficulty: Medium",
            "1. Choose a wall for the entrance.",
            "2. Plan the hidden doorway.",
            "3. Connect the piston mechanism.",
            "4. Test the opening and closing."
        },
        {
            "REDSTONE PUZZLE",
            "Materials: Redstone, repeaters, buttons",
            "Difficulty: Medium",
            "1. Build a puzzle room.",
            "2. Place the control buttons.",
            "3. Connect the redstone circuit.",
            "4. Test the puzzle solution."
        },
        {
            "MOB CHALLENGE ROOM",
            "Materials: Building blocks, lights, signs",
            "Difficulty: Easy",
            "1. Build an enclosed arena.",
            "2. Add marked challenge areas.",
            "3. Add lighting and an exit.",
            "4. Test the room in Creative mode."
        },
        {
            "WATER MAZE",
            "Materials: Water, signs, blocks",
            "Difficulty: Easy",
            "1. Create a maze layout.",
            "2. Add water channels.",
            "3. Mark the correct route.",
            "4. Test the paths."
        },
        {
            "SECRET VAULT",
            "Materials: Blocks, buttons, signs",
            "Difficulty: Hard",
            "1. Build a vault room.",
            "2. Add puzzle clues.",
            "3. Connect the entrance mechanism.",
            "4. Test the solution."
        }
    };

    public TrapLibraryScreen() {
        super(Component.literal("TRAP LIBRARY"));
    }

    @Override
    protected void init() {
        clearWidgets();

        int left = Math.max(12, width / 2 - 210);
        int top = 65;

        for (int i = 0; i < names.length; i++) {
            final int index = i;

            addRenderableWidget(
                Button.builder(
                    Component.literal(names[i]),
                    button -> selected = index
                ).bounds(left, top + i * 35, 145, 27).build()
            );
        }

        addRenderableWidget(
            Button.builder(
                Component.literal("Close"),
                button -> onClose()
            ).bounds(width - 95, height - 35, 80, 22).build()
        );
    }

    @Override
    public void extractRenderState(
        GuiGraphicsExtractor graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        int left = Math.max(12, width / 2 - 210);
        int panelX = left + 160;
        int panelY = 65;
        int panelWidth = Math.min(260, width - panelX - 12);

        graphics.fill(0, 0, width, height, 0xFF101827);
        graphics.fill(left - 5, 42, width - 10, height - 45, 0xFF1B2940);
        graphics.fill(panelX, panelY, panelX + panelWidth,
            height - 55, 0xFF263A55);

        graphics.centeredText(
            font,
            "TRAP LIBRARY 3.0",
            width / 2,
            15,
            0xFF55DDFF
        );

        graphics.text(
            font,
            "BLUEPRINT CATEGORIES",
            left,
            48,
            0xFFFFFFFF
        );

        graphics.text(
            font,
            details[selected][0],
            panelX + 12,
            panelY + 15,
            0xFF55DDFF
        );

        for (int i = 1; i < details[selected].length; i++) {
            graphics.text(
                font,
                details[selected][i],
                panelX + 12,
                panelY + 42 + (i - 1) * 20,
                0xFFFFFFFF
            );
        }

        graphics.text(
            font,
            "3D PREVIEW: COMING NEXT",
            panelX + 12,
            height - 85,
            0xFFFFCC66
        );
    }
}
