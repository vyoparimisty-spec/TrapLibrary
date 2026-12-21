
package com.nanu.traplibrary;

import java.util.List;

public final class TrapBlueprints {

    private TrapBlueprints() {}

    private enum Type {
        DOOR, WALL, FLOOR, BRIDGE, VAULT, PIT,
        PUZZLE, REDSTONE, PISTON, DISPENSER,
        CANNON, ORBITAL, LASER, MULTI_CANNON,
        TOWER, FORTRESS, DUNGEON, ARENA,
        MAZE, WATER_MAZE, LAVA_MAZE, ICE_MAZE,
        MOVING, FLYING, ROTATING, BASE, TEMPLE,
        CHALLENGE, MECHANICAL
    }

    private record Design(
        String id,
        String name,
        String category,
        String description,
        Type type,
        int width,
        int depth,
        int height
    ) {}

    private static Design d(
        String id, String name, String category,
        String description, Type type,
        int width, int depth, int height
    ) {
        return new Design(
            id, name, category, description,
            type, width, depth, height
        );
    }

    private static final List<Design> DESIGNS = List.of(

        // HIDDEN TRAPS

        d("hidden_piston_door", "Hidden Piston Door", "Hidden Traps",
            "A concealed entrance inside a wall.", Type.DOOR, 9, 3, 6),

        d("secret_false_wall", "Secret False Wall", "Hidden Traps",
            "A hidden passage disguised as a wall.", Type.WALL, 9, 3, 6),

        d("hidden_floor", "Hidden Floor Trap", "Hidden Traps",
            "A concealed floor with a lower chamber.", Type.FLOOR, 11, 11, 6),

        d("disappearing_bridge", "Disappearing Bridge", "Hidden Traps",
            "A bridge with a retractable central section.", Type.BRIDGE, 15, 7, 6),

        d("secret_vault", "Secret Vault", "Hidden Traps",
            "A reinforced underground vault.", Type.VAULT, 15, 15, 8),

        d("hidden_pit", "Hidden Pit Room", "Hidden Traps",
            "A concealed chamber beneath a platform.", Type.PIT, 11, 11, 9),

        d("secret_underground_base", "Secret Underground Base", "Hidden Traps",
            "A large concealed underground base.", Type.BASE, 21, 21, 10),

        d("camouflage_entrance", "Camouflage Entrance", "Hidden Traps",
            "A hidden entrance integrated into a structure.", Type.DOOR, 11, 5, 7),

        d("piston_floor", "Piston Floor System", "Hidden Traps",
            "A piston-themed floor structure.", Type.PISTON, 11, 11, 6),

        d("hidden_treasure_room", "Hidden Treasure Room", "Hidden Traps",
            "A concealed treasure chamber.", Type.VAULT, 13, 13, 7),

        // REDSTONE PUZZLES

        d("pressure_plate_puzzle", "Pressure Plate Puzzle", "Redstone Puzzles",
            "A room with multiple pressure plate stations.", Type.PUZZLE, 11, 11, 5),

        d("tripwire_challenge", "Tripwire Challenge", "Redstone Puzzles",
            "A tripwire-themed challenge room.", Type.REDSTONE, 13, 9, 6),

        d("piston_trapdoor", "Piston Trapdoor", "Redstone Puzzles",
            "A piston-based trapdoor structure.", Type.PISTON, 9, 9, 6),

        d("combination_lock", "Combination Lock Room", "Redstone Puzzles",
            "A secure entrance with a combination panel.", Type.PUZZLE, 11, 7, 6),

        d("timed_door", "Timed Door Mechanism", "Redstone Puzzles",
            "A timed challenge entrance.", Type.REDSTONE, 9, 7, 5),

        d("multi_switch_puzzle", "Multi-Switch Puzzle", "Redstone Puzzles",
            "A room with several switch stations.", Type.PUZZLE, 13, 11, 6),

        d("redstone_lab", "Redstone Laboratory", "Redstone Puzzles",
            "A large redstone laboratory.", Type.REDSTONE, 17, 13, 8),

        d("redstone_maze", "Redstone Maze", "Redstone Puzzles",
            "A maze with redstone-themed pathways.", Type.MAZE, 17, 17, 6),

        d("secret_button_room", "Secret Button Room", "Redstone Puzzles",
            "A concealed control-room puzzle.", Type.PUZZLE, 11, 11, 6),

        d("logic_gate_chamber", "Logic Gate Chamber", "Redstone Puzzles",
            "A chamber themed around redstone logic.", Type.REDSTONE, 13, 9, 7),

        d("multi_stage_lock", "Multi-Stage Lock", "Redstone Puzzles",
            "A secure entrance with multiple sections.", Type.PUZZLE, 13, 7, 7),

        // DISPENSER BUILDS

        d("dispenser_corridor", "Dispenser Corridor", "Dispenser Builds",
            "A corridor with dispenser-themed stations.", Type.DISPENSER, 15, 7, 6),

        d("arrow_challenge", "Arrow Challenge Room", "Dispenser Builds",
            "An archery-themed challenge room.", Type.DISPENSER, 13, 13, 6),

        d("dispenser_tower", "Dispenser Tower", "Dispenser Builds",
            "A tall dispenser-themed tower.", Type.TOWER, 9, 9, 15),

        d("multi_dispenser_room", "Multi-Dispenser Room", "Dispenser Builds",
            "A room with dispenser stations around its walls.", Type.DISPENSER, 13, 13, 7),

        d("target_gallery", "Target Gallery", "Dispenser Builds",
            "A multi-level target practice gallery.", Type.CHALLENGE, 17, 9, 8),

        d("projectile_arena", "Projectile Arena", "Dispenser Builds",
            "A large enclosed challenge arena.", Type.ARENA, 19, 19, 9),

        // GIANT CANNONS

        d("mega_tnt_cannon", "Mega TNT Cannon", "Giant Cannons",
            "A giant TNT cannon-themed construction.", Type.CANNON, 19, 9, 10),

        d("long_range_cannon", "Long-Range Cannon", "Giant Cannons",
            "A large cannon with an extended barrel.", Type.CANNON, 23, 9, 10),

        d("multi_barrel_cannon", "Multi-Barrel Cannon", "Giant Cannons",
            "A giant structure with several decorative barrels.", Type.MULTI_CANNON, 21, 13, 12),

        d("automatic_dispenser_cannon", "Automatic Dispenser Cannon", "Giant Cannons",
            "A dispenser-themed cannon construction.", Type.DISPENSER, 17, 11, 9),

        d("giant_siege_cannon", "Giant Siege Cannon", "Giant Cannons",
            "A massive siege-themed Minecraft structure.", Type.CANNON, 25, 15, 14),

        d("orbital_strike_cannon", "Orbital Strike Cannon", "Giant Cannons",
            "A fictional orbital cannon with a giant central tower.", Type.ORBITAL, 25, 25, 25),

        d("orbital_laser_tower", "Orbital Laser Tower", "Giant Cannons",
            "A futuristic laser-themed tower.", Type.LASER, 17, 17, 27),

        d("orbital_cannon_base", "Orbital Cannon Base", "Giant Cannons",
            "A huge base supporting an orbital cannon.", Type.ORBITAL, 31, 31, 13),

        d("skyfall_tower", "Skyfall Challenge Tower", "Giant Cannons",
            "A tall tower with multiple platforms.", Type.TOWER, 15, 15, 31),

        d("heavy_cannon", "Heavy Fortress Cannon", "Giant Cannons",
            "A large fortress-mounted cannon.", Type.CANNON, 21, 13, 13),

        d("twin_cannon", "Twin Cannon", "Giant Cannons",
            "Two parallel decorative cannon structures.", Type.MULTI_CANNON, 19, 13, 11),

        d("triple_barrel", "Triple Barrel Cannon", "Giant Cannons",
            "A three-barrel cannon construction.", Type.MULTI_CANNON, 23, 15, 13),

        d("fortress_artillery", "Fortress Artillery Platform", "Giant Cannons",
            "A raised artillery-themed platform.", Type.FORTRESS, 25, 19, 11),

        // MAZES AND CHALLENGES

        d("lava_maze", "Lava Maze", "Maze Challenges",
            "A lava-themed maze.", Type.LAVA_MAZE, 19, 19, 6),

        d("water_maze", "Water Maze", "Maze Challenges",
            "A water-themed maze.", Type.WATER_MAZE, 19, 19, 6),

        d("ice_maze", "Ice Maze", "Maze Challenges",
            "A slippery ice-themed maze.", Type.ICE_MAZE, 19, 19, 6),

        d("glass_maze", "Glass Maze", "Maze Challenges",
            "A maze with glass partitions.", Type.MAZE, 19, 19, 6),

        d("underground_labyrinth", "Underground Labyrinth", "Maze Challenges",
            "A large underground maze.", Type.MAZE, 25, 25, 8),

        d("falling_floor_challenge", "Falling Floor Challenge", "Maze Challenges",
            "A multi-section floor challenge.", Type.FLOOR, 17, 17, 8),

        d("moving_platform_puzzle", "Moving Platform Puzzle", "Maze Challenges",
            "A multi-level platform challenge.", Type.MOVING, 17, 17, 11),

        d("mob_challenge_room", "Mob Challenge Room", "Maze Challenges",
            "An enclosed mob challenge room.", Type.ARENA, 19, 19, 9),

        d("parkour_trap_course", "Parkour Trap Course", "Maze Challenges",
            "A multi-stage parkour course.", Type.CHALLENGE, 21, 13, 13),

        d("vertical_maze", "Vertical Maze", "Maze Challenges",
            "A maze with stacked levels.", Type.MAZE, 15, 15, 17),

        // GIANT STRUCTURES

        d("mega_trap_tower", "Mega Trap Tower", "Giant Structures",
            "A huge multi-floor tower.", Type.TOWER, 21, 21, 31),

        d("underground_trap_facility", "Underground Trap Facility", "Giant Structures",
            "A large underground facility.", Type.BASE, 31, 31, 15),

        d("fortress_challenge", "Fortress Challenge", "Giant Structures",
            "A fortress with multiple challenge areas.", Type.FORTRESS, 31, 31, 17),

        d("multi_level_dungeon", "Multi-Level Dungeon", "Giant Structures",
            "A dungeon with several connected floors.", Type.DUNGEON, 25, 25, 19),

        d("giant_puzzle_temple", "Giant Puzzle Temple", "Giant Structures",
            "A large temple with puzzle chambers.", Type.TEMPLE, 31, 31, 19),

        d("ancient_mechanical_temple", "Ancient Mechanical Temple", "Giant Structures",
            "A mechanical temple construction.", Type.MECHANICAL, 31, 31, 21),

        d("challenge_castle", "Challenge Castle", "Giant Structures",
            "A castle with multiple challenge rooms.", Type.FORTRESS, 31, 31, 21),

        d("giant_vault_complex", "Giant Vault Complex", "Giant Structures",
            "A multi-room secure vault.", Type.VAULT, 25, 25, 15),

        // MECHANICAL BUILDS

        d("flying_machine_challenge", "Flying Machine Challenge", "Mechanical Builds",
            "A flying-machine-themed challenge structure.", Type.FLYING, 19, 13, 13),

        d("moving_wall_system", "Moving Wall System", "Mechanical Builds",
            "A mechanical room with moving-wall sections.", Type.MOVING, 17, 11, 9),

        d("rotating_room", "Rotating Room", "Mechanical Builds",
            "A rotating-room design concept.", Type.ROTATING, 15, 15, 11),

        d("automatic_door_network", "Automatic Door Network", "Mechanical Builds",
            "A connected network of door structures.", Type.DOOR, 21, 17, 7),

        d("giant_mechanical_puzzle", "Giant Mechanical Puzzle", "Mechanical Builds",
            "A large mechanical puzzle structure.", Type.MECHANICAL, 25, 25, 17),

        d("piston_labyrinth", "Piston Labyrinth", "Mechanical Builds",
            "A maze with piston-themed structures.", Type.PISTON, 19, 19, 9),

        d("moving_bridge", "Moving Bridge System", "Mechanical Builds",
            "A bridge with mechanical sections.", Type.MOVING, 19, 7, 9),

        d("mechanical_tower", "Mechanical Tower", "Mechanical Builds",
            "A tall tower with mechanical floors.", Type.MECHANICAL, 17, 17, 25),

        d("flying_machine_hangar", "Flying Machine Hangar", "Mechanical Builds",
            "A large flying machine hangar.", Type.FLYING, 25, 19, 13),

        // SPECIAL TRAPS

        d("sand_fall_room", "Sandfall Room", "Special Traps",
            "A falling-block-themed chamber.", Type.FLOOR, 13, 13, 7),

        d("gravel_challenge", "Gravel Challenge", "Special Traps",
            "A gravel-themed challenge room.", Type.CHALLENGE, 13, 13, 7),

        d("obsidian_escape", "Obsidian Escape Room", "Special Traps",
            "A reinforced escape-room construction.", Type.DUNGEON, 17, 17, 9),

        d("nether_challenge", "Nether Challenge Room", "Special Traps",
            "A Nether-themed challenge structure.", Type.LAVA_MAZE, 17, 17, 9),

        d("end_challenge", "End Challenge Room", "Special Traps",
            "An End-themed challenge chamber.", Type.ARENA, 17, 17, 9),

        d("crystal_chamber", "Crystal Chamber", "Special Traps",
            "A crystal-themed room with a central platform.", Type.VAULT, 15, 15, 11),

        d("multi_room_escape", "Multi-Room Escape", "Special Traps",
            "A connected sequence of escape rooms.", Type.DUNGEON, 25, 17, 11),

        d("mob_arena", "Mob Arena", "Special Traps",
            "A large enclosed mob challenge arena.", Type.ARENA, 25, 25, 13),

        d("puzzle_tower", "Puzzle Tower", "Special Traps",
            "A vertical tower containing puzzle floors.", Type.TOWER, 15, 15, 25),

        d("grand_vault", "Grand Vault", "Special Traps",
            "A large reinforced vault.", Type.VAULT, 21, 21, 13)
    );

    public static int getDesignCount() {
        return DESIGNS.size();
    }

    public static BlueprintLibrary createLibrary() {
        BlueprintLibrary library = new BlueprintLibrary();

        for (Design design : DESIGNS) {
            library.add(createBlueprint(design));
        }

        return library;
    }

    private static Blueprint createBlueprint(Design design) {
        Blueprint blueprint = new Blueprint(
            design.id(),
            design.name(),
            design.category(),
            design.description()
        );

        for (int y = 0; y < design.height(); y++) {
            BlueprintLayer layer = new BlueprintLayer(
                y + 1,
                layerName(y, design.height())
            );

            for (int x = 0; x < design.width(); x++) {
                for (int z = 0; z < design.depth(); z++) {
                    String block = blockAt(design, x, z, y);

                    if (block != null) {
                        layer.addBlock(x, z, block);
                    }
                }
            }

            blueprint.addLayer(layer);
        }

        return blueprint;
    }

    private static String layerName(int y, int height) {
        if (y == 0) return "Foundation";
        if (y == 1) return "Lower Structure";
        if (y == height - 1) return "Roof / Top";
        return "Construction Layer " + (y + 1);
    }

    private static String blockAt(
        Design d, int x, int z, int y
    ) {
        int w = d.width();
        int depth = d.depth();

        int cx = w / 2;
        int cz = depth / 2;

        boolean edge =
            x == 0 || z == 0 ||
            x == w - 1 || z == depth - 1;

        boolean corner =
            (x == 0 || x == w - 1) &&
            (z == 0 || z == depth - 1);

        boolean center = x == cx && z == cz;
        boolean cross = x == cx || z == cz;

        boolean inner =
            x > 1 && z > 1 &&
            x < w - 2 && z < depth - 2;

        boolean checker = (x + z) % 2 == 0;

        switch (d.type()) {

            case DOOR:
            case WALL:
                if (y == 0 || edge)
                    return "minecraft:stone_bricks";
                if (center && y < d.height() - 1)
                    return "minecraft:iron_block";
                if (y == 1 && cross)
                    return "minecraft:redstone_block";
                return null;

            case FLOOR:
                if (y == 0)
                    return "minecraft:deepslate_bricks";
                if (edge)
                    return "minecraft:stone_bricks";
                if (y == 1 && center)
                    return "minecraft:iron_trapdoor";
                if (y == 1 && cross)
                    return "minecraft:redstone_lamp";
                if (y == 2 && inner && checker)
                    return "minecraft:glass";
                return null;

            case BRIDGE:
                if (y == 0 && Math.abs(z - cz) <= 1)
                    return "minecraft:stone_bricks";
                if (y == 1 && z == cz)
                    return "minecraft:iron_block";
                if (edge && y < 3)
                    return "minecraft:stone_bricks";
                if (y == 2 && z == cz)
                    return "minecraft:glass";
                return null;

            case VAULT:
                if (y == 0)
                    return "minecraft:obsidian";
                if (edge)
                    return "minecraft:polished_deepslate";
                if (y == 1 && center)
                    return "minecraft:diamond_block";
                if (y == 1 && cross)
                    return "minecraft:gold_block";
                if (corner && y % 2 == 0)
                    return "minecraft:iron_block";
                return null;

            case PIT:
                if (y == 0)
                    return "minecraft:stone_bricks";
                if (edge)
                    return "minecraft:deepslate_bricks";
                if (center && y == 1)
                    return "minecraft:iron_trapdoor";
                return null;

            case PUZZLE:
                if (y == 0)
                    return "minecraft:polished_deepslate";
                if (edge)
                    return "minecraft:stone_bricks";
                if (y == 1 && cross)
                    return "minecraft:stone_button";
                if (y == 1 && corner)
                    return "minecraft:redstone_lamp";
                if (y == 2 && center)
                    return "minecraft:gold_block";
                if (y == 2 && cross)
                    return "minecraft:redstone_block";
                return null;

            case REDSTONE:
                if (y == 0)
                    return "minecraft:stone_bricks";
                if (edge)
                    return "minecraft:polished_deepslate";
                if (y == 1 && cross)
                    return "minecraft:redstone_block";
                if (y == 1 && center)
                    return "minecraft:repeater";
                if (y == 2 && corner)
                    return "minecraft:redstone_lamp";
                if (y == 2 && center)
                    return "minecraft:observer";
                return null;

            case PISTON:
                if (y == 0)
                    return "minecraft:stone_bricks";
                if (edge)
                    return "minecraft:deepslate_bricks";
                if (y == 1 && cross)
                    return "minecraft:piston";
                if (y == 1 && center)
                    return "minecraft:sticky_piston";
                if (y == 2 && center)
                    return "minecraft:iron_block";
                return null;

            case DISPENSER:
                if (y == 0)
                    return "minecraft:stone_bricks";
                if (edge)
                    return "minecraft:polished_deepslate";
                if (y == 1 && cross)
                    return "minecraft:dispenser";
                if (y == 1 && corner)
                    return "minecraft:target";
                if (y == 2 && center)
                    return "minecraft:observer";
                return null;

            case CANNON:
                if (y == 0)
                    return "minecraft:deepslate_bricks";
                if (edge)
                    return "minecraft:iron_block";
                if (y >= 1 && y <= 4 && z == cz)
                    return "minecraft:polished_blackstone";
                if (y >= 1 && y <= 4 && x == cx)
                    return "minecraft:polished_blackstone";
                if (y == 2 && center)
                    return "minecraft:tnt";
                if (y == 3 && center)
                    return "minecraft:dispenser";
                return null;

            case ORBITAL:
            case LASER:
                if (y == 0)
                    return "minecraft:obsidian";
                if (edge && y < 3)
                    return "minecraft:polished_deepslate";
                if (center && y < d.height() - 1)
                    return "minecraft:iron_block";
                if (cross && y > 1 && y < d.height() - 1)
               
