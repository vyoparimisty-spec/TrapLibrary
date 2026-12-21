
package com.nanu.traplibrary;

public class TrapBlueprints {

    public static BlueprintLibrary createLibrary() {
        BlueprintLibrary library = new BlueprintLibrary();

        library.add(createSimplePitBlueprint());

        return library;
    }

    private static Blueprint createSimplePitBlueprint() {
        Blueprint blueprint = new Blueprint(
            "simple_pit",
            "Simple Pit Trap",
            "Beginner",
            "A basic Minecraft floor-opening puzzle build."
        );

        BlueprintLayer floor = new BlueprintLayer(
            1,
            "Foundation"
        );

        floor.addBlock(-1, -1, "minecraft:stone");
        floor.addBlock(0, -1, "minecraft:stone");
        floor.addBlock(1, -1, "minecraft:stone");

        floor.addBlock(-1, 0, "minecraft:stone");
        floor.addBlock(1, 0, "minecraft:stone");

        floor.addBlock(-1, 1, "minecraft:stone");
        floor.addBlock(0, 1, "minecraft:stone");
        floor.addBlock(1, 1, "minecraft:stone");

        BlueprintLayer walls = new BlueprintLayer(
            2,
            "Outer Walls"
        );

        walls.addBlock(-1, -1, "minecraft:stone_bricks");
        walls.addBlock(1, -1, "minecraft:stone_bricks");
        walls.addBlock(-1, 1, "minecraft:stone_bricks");
        walls.addBlock(1, 1, "minecraft:stone_bricks");

        blueprint.addLayer(floor);
        blueprint.addLayer(walls);

        return blueprint;
    }
}
