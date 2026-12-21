
package com.nanu.traplibrary;

import java.util.ArrayList;
import java.util.List;

/**
 * Trap Library — Expanded Minecraft Blueprint Catalogue
 *
 * Each blueprint contains layered Minecraft block coordinates.
 * Coordinates:
 * X = horizontal
 * Z = depth
 * Layer number = vertical position
 *
 * This catalogue generates structural blueprints.
 * Functional redstone logic, 3D rendering and hologram placement
 * are separate systems.
 */
public final class TrapBlueprints {

    private TrapBlueprints() {}

    private enum DesignType {
        HIDDEN_DOOR,
        FALSE_WALL,
        FLOOR_TRAP,
        BRIDGE,
        VAULT,
        PIT,
        SPIKE_ROOM,
        MAZE,
        WATER_MAZE,
        LAVA_MAZE,
        ICE_MAZE,
        PUZZLE,
        REDSTONE,
        COMBINATION,
        TIMED,
        PISTON,
        DISPENSER,
        ARROW,
        TNT,
        CANNON,
        ORBITAL,
        TOWER,
        FORTRESS,
        DUNGEON,
        ARENA,
        MOVING,
        FLYING,
        ROTATING,
        LABYRINTH,
        SECRET_BASE,
        CHALLENGE,
        LASER_THEME,
        MULTIBARREL,
        SIEGE,
        SKYFALL,
        MECHANICAL
    }

    private record Design(
        String id,
        String name,
        String category,
        String description,
        DesignType type,
        int width,
        int depth,
        int height
    ) {}

    private static final List<Design> DESIGNS = List.of(

        // =========================================
        // HIDDEN TRAPS
        // =========================================

        d("hidden_piston_door", "Hidden Piston Door", "Hidden Traps",
          "A concealed entrance built into a wall.", DesignType.HIDDEN_DOOR, 9, 3, 6),

        d("secret_false_wall", "Secret False Wall", "Hidden Traps",
          "A hidden passage disguised as a normal wall.", DesignType.FALSE_WALL, 9, 3, 6),

        d("hidden_floor", "Hidden Floor Trap", "Hidden Traps",
          "A concealed floor section with a lower chamber.", DesignType.FLOOR_TRAP, 9, 9, 5),

        d("disappearing_bridge", "Disappearing Bridge", "Hidden Traps",
          "A bridge structure with a retractable central section.", DesignType.BRIDGE, 13, 5, 5),

        d("secret_vault", "Secret Vault", "Hidden Traps",
          "A reinforced underground treasure room.", DesignType.VAULT, 13, 13, 7),

        d("hidden_pit", "Hidden Pit Room", "Hidden Traps",
          "A concealed chamber beneath a platform.", DesignType.PIT, 11, 11, 8),

        d("secret_underground_base", "Secret Underground Base", "Hidden Traps",
          "A large concealed underground facility.", DesignType.SECRET_BASE, 19, 19, 9),

        d("camouflage_entrance", "Camouflage Entrance", "Hidden Traps",
          "A concealed entrance integrated into its surroundings.", DesignType.HIDDEN_DOOR, 11, 5, 7),

        d("piston_floor", "Piston Floor System", "Hidden Traps",
          "A floor structure designed around piston sections.", DesignType.PISTON, 11, 11, 5),

        d("hidden_treasure_room", "Hidden Treasure Room", "Hidden Traps",
          "A concealed room with a central treasure platform.", DesignType.VAULT, 13, 11, 7),

        // =========================================
        // REDSTONE TRAPS AND PUZZLES
        // =========================================

        d("pressure_plate_puzzle", "Pressure Plate Puzzle", "Redstone Puzzles",
          "A room containing multiple pressure plate stations.", DesignType.PUZZLE, 11, 11, 5),

        d("tripwire_challenge", "Tripwire Challenge", "Redstone Puzzles",
          "A challenge room with a tripwire-themed layout.", DesignType.REDSTONE, 13, 9, 5),

        d("piston_trapdoor", "Piston Trapdoor", "Redstone Puzzles",
          "A trapdoor chamber with piston sections.", DesignType.PISTON, 9, 9, 5),

        d("combination_lock", "Combination Lock Room", "Redstone Puzzles",
          "A secure entrance with a combination panel.", DesignType.COMBINATION, 11, 7, 6),

        d("timed_door", "Timed Door Mechanism", "Redstone Puzzles",
          "A timed challenge entrance structure.", DesignType.TIMED, 9, 7, 5),

        d("multi_switch_puzzle", "Multi-Switch Puzzle", "Redstone Puzzles",
          "A room with multiple switch stations.", DesignType.PUZZLE, 13, 11, 5),

        d("redstone_lab", "Redstone Laboratory", "Redstone Puzzles",
          "A large laboratory-themed redstone structure.", DesignType.REDSTONE, 17, 13, 7),

        d("redstone_maze", "Redstone Maze", "Redstone Puzzles",
          "A maze with redstone-themed pathways.", DesignType.MAZE, 17, 17, 5),

        d("secret_button_room", "Secret Button Room", "Redstone Puzzles",
          "A puzzle room with concealed control stations.", DesignType.PUZZLE, 11, 11, 5),

        d("logic_gate_chamber", "Logic Gate Chamber", "Redstone Puzzles",
          "A chamber themed around redstone logic components.", DesignType.REDSTONE, 13, 9, 6),

        d("multi_stage_lock", "Multi-Stage Lock", "Redstone Puzzles",
          "A multi-section secure entrance.", DesignType.COMBINATION, 13, 7, 7),

        // =========================================
        // DISPENSER AND PROJECTILE-THEMED BUILDS
        // =========================================

        d("dispenser_corridor", "Dispenser Corridor", "Dispenser Builds",
          "A corridor containing dispenser-themed stations.", DesignType.DISPENSER, 15, 7, 5),

        d("arrow_challenge", "Arrow Challenge Room", "Dispenser Builds",
          "An archery challenge structure.", DesignType.ARROW, 13, 13, 6),

        d("dispenser_tower", "Dispenser Tower", "Dispenser Builds",
          "A tall dispenser-themed defensive tower.", DesignType.TOWER, 9, 9, 14),

        d("multi_dispenser_room", "Multi-Dispenser Room", "Dispenser Builds",
          "A room with dispenser stations around its perimeter.", DesignType.DISPENSER, 13, 13, 6),

        d("target_gallery", "Target Gallery", "Dispenser Builds",
          "A multi-level target practice gallery.", DesignType.CHALLENGE, 17, 9, 7),

        d("projectile_arena", "Projectile Arena", "Dispenser Builds",
          "A large arena with themed dispenser structures.", DesignType.ARENA, 19, 19, 9),

        // =========================================
        // CANNONS — LARGE MINECRAFT BUILDS
        // =========================================

        d("mega_tnt_cannon", "Mega TNT Cannon", "Giant Cannons",
          "A large cannon-themed Minecraft construction.", DesignType.CANNON, 19, 9, 9),

        d("long_range_cannon", "Long-Range Cannon", "Giant Cannons",
          "An extended cannon structure with a long barrel.", DesignType.CANNON, 23, 9, 9),

        d("multi_barrel_cannon", "Multi-Barrel Cannon", "Giant Cannons",
          "A large structure with several decorative barrels.", DesignType.MULTIBARREL, 21, 13, 11),

        d("automatic_dispenser_cannon", "Automatic Dispenser Cannon", "Giant Cannons",
          "A dispenser-themed cannon construction.", DesignType.DISPENSER, 17, 11, 9),

        d("giant_siege_cannon", "Giant Siege Cannon", "Giant Cannons",
          "A huge siege-themed Minecraft structure.", DesignType.SIEGE, 25, 15, 13),

        d("orbital_strike_cannon", "Orbital Strike Cannon", "Giant Cannons",
          "A giant fictional orbital cannon with a central tower.", DesignType.ORBITAL, 25, 25, 25),

        d("orbital_laser_tower", "Orbital Laser Tower", "Giant Cannons",
          "A futuristic laser-themed tower.", DesignType.LASER_THEME, 17, 17, 27),

        d("orbital_cannon_base", "Orbital Cannon Base", "Giant Cannons",
          "A massive base supporting an orbital cannon structure.", DesignType.ORBITAL, 31, 31, 13),

        d("skyfall_tower", "Skyfall Challenge Tower", "Giant Cannons",
          "A tall tower with multiple challenge platforms.", DesignType.SKYFALL, 15, 15, 31),

        d("heavy_cannon", "Heavy Fortress Cannon", "Giant Cannons",
          "A large fortress-mounted cannon structure.", DesignType.SIEGE, 21, 13, 13),

        d("twin_cannon", "Twin Cannon", "Giant Cannons",
          "Two large parallel cannon structures.", DesignType.MULTIBARREL, 19, 13, 11),

        d("triple_barrel", "Triple Barrel Cannon", "Giant Cannons",
          "A three-barrel decorative cannon construction.", DesignType.MULTIBARREL, 23, 15, 13),

        d("fortress_artillery", "Fortress Artillery Platform", "Giant Cannons",
          "A raised artillery-themed Minecraft platform.", DesignType.SIEGE, 25, 19, 11),

        // =========================================
        // MAZES AND CHALLENGES
        // =========================================

        d("lava_maze", "Lava Maze", "Maze Challenges",
          "A maze with a lava-themed central challenge.", DesignType.LAVA_MAZE, 19, 19, 5),

        d("water_maze", "Water Maze", "Maze Challenges",
          "A maze with water-themed sections.", DesignType.WATER_MAZE, 19, 19, 5),

        d("ice_maze", "Ice Maze", "Maze Challenges",
          "A slippery ice-themed maze.", DesignType.ICE_MAZE, 19, 19, 5),

        d("glass_maze", "Glass Maze", "Maze Challenges",
          "A maze built around glass partitions.", DesignType.MAZE, 19, 19, 6),

        d("underground_labyrinth", "Underground Labyrinth", "Maze Challenges",
          "A large underground maze structure.", DesignType.LABYRINTH, 25, 25, 7),

        d("falling_floor_challenge", "Falling Floor Challenge", "Maze Challenges",
          "A challenge chamber with multiple floor sections.", DesignType.FLOOR_TRAP, 17, 17, 7),

        d("moving_platform_puzzle", "Moving Platform Puzzle", "Maze Challenges",
          "A multi-level platform challenge structure.", DesignType.MOVING, 17, 17, 11),

        d("mob_challenge_room", "Mob Challenge Room", "Maze Challenges",
          "An arena designed for Minecraft mob challenges.", DesignType.ARENA, 19, 19, 9),

        d("parkour_trap_course", "Parkour Trap Course", "Maze Challenges",
          "A multi-stage parkour challenge.", DesignType.CHALLENGE, 21, 13, 13),

        d("vertical_maze", "Vertical Maze", "Maze Challenges",
          "A maze with multiple stacked levels.", DesignType.LABYRINTH, 15, 15, 17),

        // =========================================
        // GIANT STRUCTURES
        // =========================================

        d("mega_trap_tower", "Mega Trap Tower", "Giant Structures",
          "A huge multi-floor tower structure.", DesignType.TOWER, 21, 21, 31),

        d("underground_trap_facility", "Underground Trap Facility", "Giant Structures",
          "A large underground facility with several chambers.", DesignType.SECRET_BASE, 31, 31, 15),

        d("fortress_challenge", "Fortress Challenge", "Giant Structures",
          "A large fortress with multiple challenge areas.", DesignType.FORTRESS, 31, 31, 17),

        d("multi_level_dungeon", "Multi-Level Dungeon", "Giant Structures",
          "A dungeon with several connected floors.", DesignType.DUNGEON, 25, 25, 19),

        d("giant_puzzle_temple", "Giant Puzzle Temple", "Giant Structures",
          "A large temple containing multiple puzzle chambers.", DesignType.PUZZLE, 31, 31, 19),

        d("ancient_mechanical_temple", "Ancient Mechanical Temple", "Giant Structures",
          "A large mechanical temple construction.", DesignType.MECHANICAL, 31, 31, 21),

        d("challenge_castle", "Challenge Castle", "Giant Structures",
          "A castle with multiple challenge rooms.", DesignType.FORTRESS, 31, 31, 21),

        d("giant_vault_complex", "Giant Vault Complex", "Giant Structures",
          "A multi-room secure vault construction.", DesignType.VAULT, 25, 25, 15),

        // =========================================
        // MECHANICAL AND MOVING BUILDS
        // =========================================

        d("flying_machine_challenge", "Flying Machine Challenge", "Mechanical Builds",
          "A structure designed around flying-machine-themed sections.", DesignType.FLYING, 19, 13, 13),

        d("moving_wall_system", "Moving Wall System", "Mechanical Builds",
          "A mechanical room with moving-wall-themed sections.", DesignType.MOVING, 17, 11, 9),

        d("rotating_room", "Rotating Room", "Mechanical Builds",
          "A chamber with a rotating-room design concept.", DesignType.ROTATING, 15, 15, 11),

        d("automatic_door_network", "Automatic Door Network", "Mechanical Builds",
          "A connected network of door structures.", DesignType.HIDDEN_DOOR, 21, 17, 7),

        d("giant_mechanical_puzzle", "Giant Mechanical Puzzle", "Mechanical Builds",
          "A large multi-level mechanical puzzle structure.", DesignType.MECHANICAL, 25, 25, 17),

        d("piston_labyrinth", "Piston Labyrinth", "Mechanical Builds",
          "A maze with piston-themed structures.", DesignType.PISTON, 19, 19, 9),

        d("moving_bridge", "Moving Bridge System", "Mechanical Builds",
          "A bridge with multiple mechanical sections.", DesignType.MOVING, 19, 7, 9),

        d("mechanical_tower", "Mechanical Tower", "Mechanical Builds",
          "A tall tower with mechanical floors.", DesignType.MECHANICAL, 17, 17, 25),

        d("flying_machine_hangar", "Flying Machine Hangar", "Mechanical Builds",
          "A large hangar-themed structure.", DesignType.FLYING, 25, 19, 13),

        // =========================================
        // EXTRA TRAP VARIATIONS
        // =========================================

        d("sand_fall_room", "Sandfall Room", "Special Traps",
          "A chamber with falling-block-themed sections.", DesignType.FLOOR_TRAP, 13, 13, 7),

        d("gravel_challenge", "Gravel Challenge", "Special Traps",
          "A challenge room themed around falling gravel.", DesignType.CHALLENGE, 13, 13, 7),

        d("obsidian_escape", "Obsidian Escape Room", "Special Traps",
          "A reinforced escape-room construction.", DesignType.DUNGEON, 17, 17, 9),

        d("nether_challenge", "Nether Challenge Room", "Special Traps",
          "A Nether-themed challenge structure.", DesignType.LAVA_MAZE, 17, 17, 9),

        d("end_challenge", "End Challenge Room", "Special Traps",
          "An End-themed challenge chamber.", DesignType.ARENA, 17, 17, 9),

        d("crystal_chamber", "Crystal Chamber", "Special Traps",
          "A crystal-themed room with a central platform.", DesignType.VAULT, 15, 15, 11),

        d("multi_room_escape", "Multi-Room Escape", "Special Traps",
          "A connected sequence of escape-room chambers.", DesignType.DUNGEON, 25, 17, 11),

        d("mob_arena", "Mob Arena", "Special Traps",
          "A large enclosed arena for Minecraft mob challenges.", DesignType.ARENA, 25, 25, 13),

        d("puzzle_tower", "Puzzle Tower", "Special Traps",
          "A vertical tower containing puzzle floors.", DesignType.TOWER, 15, 15, 25),

        d("grand_vault", "Grand Vault", "Special Traps",
          "A large reinforced vault with a central chamber.", DesignType.VAULT, 21, 21, 13)
    );

    private static Design d(
        String id,
        String name,
        String category,
        String description,
        DesignType type,
        int width,
        int depth,
        int height
    ) {
        return new Design(
            id, name, category, description, type,
            width, depth, height
        );
    }

    public static BlueprintLibrary createLibrary() {
        BlueprintLibrary library = new BlueprintLibrary();

        for (Design design : DESIGNS) {
            library.add(createBlueprint(design));
        }

        return library;
    }

    public static int getDesignCount() {
        return DESIGNS.size();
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
                getLayerName(y, design.height())
            );

            for (int x = 0; x < design.width(); x++) {
                for (int z = 0; z < design.depth(); z++) {
                    String block = getBlock(
                        design, x, z, y
                    );

                    if (block != null) {
                        layer.addBlock(x, z, block);
                    }
                }
            }

            blueprint.addLayer(layer);
        }

        return blueprint;
    }

    private static String getLayerName(int y, int height) {
        if (y == 0) return "Foundation";
        if (y == height - 1) return "Roof / Top";
        if (y == 1) return "Lower Structure";
        return "Construction Layer " + (y + 1);
    }

    private static String getBlock(
        Design d, int x, int z, int y
    ) {
        int w = d.width();
        int dep = d.depth();

        boolean edge =
            x == 0 || z == 0 ||
            x == w - 1 || z == dep - 1;

        boolean corner =
            (x == 0 || x == w - 1) &&
            (z == 0 || z == dep - 1);

        int cx = w / 2;
        int cz = dep / 2;

        boolean center = x == cx && z == cz;

        boolean inner =
            x > 1 && z > 1 &&
            x < w - 2 && z < dep - 2;

        boolean cross =
            x == cx || z == cz;

        boolean checker =
            (x + z) % 2 == 0;

        switch (d.type()) {

            case HIDDEN_DOOR:
                if (y == 0) return "minecraft:stone_bricks";
                if (edge) return "minecraft:deepslate_bricks";
                if (center && y < d.height() - 1)
                    return "minecraft:iron_block";
                if (y == 1 && z == cz)
                    return "minecraft:redstone_block";
                return inner && y == 1
                    ? "minecraft:polished_deepslate" : null;

            case FALSE_WALL:
                if (edge || y == 0)
                    return "minecraft:stone_bricks";
                if (x == cx && y < d.height() - 1)
                    return "minecraft:polished_deepslate";
                if (y == 1 && z == cz)
                    return "minecraft:iron_block";
                return null;

            case FLOOR_TRAP:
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
                if (y == 0 && z == cz)
                    return "minecraft:stone_bricks";
                if (y == 0 && (z == cz - 1 || z == cz + 1))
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
                if (y == d.height() - 1 && edge)
                    return "minecraft:deepslate_bricks";
                if (y > 1 && y < d.height() - 1 && corner)
                    return "minecraft:iron_block";
                return null;

            case PIT:
                if (y == 0)
                    ret
