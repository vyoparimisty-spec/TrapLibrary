
package com.nanu.traplibrary;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class TrapLibraryScreen extends Screen {

    private String selected = "Welcome to Trap Library";

    public TrapLibraryScreen() {
        super(Component.literal("TRAP LIBRARY"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int y = 55;

        addRenderableWidget(Button.builder(
            Component.literal("Hidden Entrances"),
            button -> selected = "Hidden Entrances\n\nMaterials:\nStone, stairs, redstone\n\nBuild guide:\n1. Choose a suitable wall.\n2. Plan a concealed doorway.\n3. Add a hidden opening mechanism."
        ).bounds(center - 100, y, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Redstone Mechanisms"),
            button -> selected = "Redstone Mechanisms\n\nMaterials:\nRedstone dust, repeaters, blocks\n\nBuild guide:\n1. Place your mechanism.\n2. Connect the redstone circuit.\n3. Test the circuit in Creative mode."
        ).bounds(center - 100, y + 28, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Mob Challenge Rooms"),
            button -> selected = "Mob Challenge Rooms\n\nMaterials:\nBuilding blocks, lights, signs\n\nBuild guide:\n1. Build an enclosed arena.\n2. Add clearly marked challenge areas.\n3. Add an exit and lighting."
        ).bounds(center - 100, y + 56, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Water & Movement"),
            button -> selected = "Water & Movement Puzzles\n\nMaterials:\nWater, signs, blocks\n\nBuild guide:\n1. Create a water course.\n2. Add different paths.\n3. Test player movement."
        ).bounds(center - 100, y + 84, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Puzzle Vaults"),
            button -> selected = "Puzzle Vaults\n\nMaterials:\nBlocks, signs, buttons\n\nBuild guide:\n1. Build a vault room.\n2. Add puzzle clues.\n3. Test the solution."
        ).bounds(center - 100, y + 112, 200, 22).build());

        addRenderableWidget(Button.builder(
            Component.literal("Close"),
            button -> onClose()
        ).bounds(center - 100, y + 150, 200, 20).build());
    }

    @Override
    public void extractRenderState(
        net.minecraft.client.gui.GuiGraphicsExtractor graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        graphics.centeredText(
            this.font,
            Component.literal(selected),
            this.width / 2,
            20,
            0xFFFFFFFF
        );
    }
}
