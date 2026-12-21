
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
        {"HIDDEN PISTON DOOR", "Materials: Stone, pistons, redstone",
         "Difficulty: Medium", "1. Choose an entrance wall.",
         "2. Plan the doorway.", "3. Connect the mechanism.",
         "4. Test the opening."},
        {"REDSTONE PUZZLE", "Materials: Redstone, repeaters, buttons",
         "Difficulty: Medium", "1. Build a puzzle room.",
         "2. Place control buttons.", "3. Connect the circuit.",
         "4. Test the solution."},
        {"MOB CHALLENGE ROOM", "Materials: Blocks, lights, signs",
         "Difficulty: Easy", "1. Build an arena.",
         "2. Add challenge areas.", "3. Add lighting and an exit.",
         "4. Test the room."},
        {"WATER MAZE", "Materials: Water, signs, blocks",
         "Difficulty: Easy", "1. Create a maze layout.",
         "2. Add water channels.", "3. Mark the route.",
         "4. Test the paths."},
        {"SECRET VAULT", "Materials: Blocks, buttons, signs",
         "Difficulty: Hard", "1. Build a vault room.",
         "2. Add puzzle clues.", "3. Connect the entrance.",
         "4. Test the solution."}
    };

    public TrapLibraryScreen() {
        super(Component.literal("TRAP LIBRARY"));
    }

    @Override
    protected void init() {
        clearWidgets();

        int left = Math.max(12, width / 2 - 210);

        for (int i = 0; i < names.length; i++) {
            final int index = i;

            addRenderableWidget(Button.builder(
                Component.literal(names[i]),
                button -> selected = index
            ).bounds(left, 75 + i * 35, 145, 27).build());
        }

        addRenderableWidget(Button.builder(
            Component.literal("Close"),
            button -> onClose()
        ).bounds(width - 95, height - 35, 80, 22).build());
    }

    private void drawSchematic(GuiGraphicsExtractor g, int x, int y) {
        int cell = 13;

        int[][] blocks = {
            {0,0,0,0,1,1,0,0,0,0},
            {0,0,0,1,2,2,1,0,0,0},
            {0,0,1,2,3,3,2,1,0,0},
            {0,1,2,3,3,3,3,2,1,0},
            {1,1,1,1,1,1,1,1,1,1},
            {0,0,0,0,4,4,0,0,0,0}
        };

        for (int row = 0; row < blocks.length; row++) {
            for (int col = 0; col < blocks[row].length; col++) {
                int color;

                switch (blocks[row][col]) {
                    case 1: color = 0xFF777777; break;
                    case 2: color = 0xFF55AAFF; break;
                    case 3: color = 0xFFCC5555; break;
                    case 4: color = 0xFF55CC66; break;
                    default: color = 0xFF263A55;
                }

                int bx = x + col * cell;
                int by = y + row * cell;

                g.fill(bx, by, bx + cell - 1,
                    by + cell - 1, color);
            }
        }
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

        graphics.centeredText(font, "TRAP LIBRARY 3.0",
            width / 2, 15, 0xFF55DDFF);

        graphics.text(font, "BLUEPRINTS", left, 48, 0xFFFFFFFF);
        graphics.text(font, details[selected][0],
            panelX + 10, panelY + 12, 0xFF55DDFF);

        for (int i = 1; i < details[selected].length; i++) {
            graphics.text(font, details[selected][i],
                panelX + 10, panelY + 32 + (i - 1) * 16,
                0xFFFFFFFF);
        }

        graphics.text(font, "BLOCK SCHEMATIC",
            panelX + 10, height - 150, 0xFFFFCC66);

        drawSchematic(graphics, panelX + 10, height - 132);

        graphics.text(font, "Preview: 2D schematic",
            panelX + 10, height - 42, 0xFF55DDFF);
    }
}
