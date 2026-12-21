package com.nanu.traplibrary;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;

import static net.minecraft.commands.Commands.literal;

public class TrapLibraryMod implements ModInitializer {
    private static final String[] CATEGORIES = {
        "Hidden entrances",
        "Redstone mechanisms",
        "Mob challenge rooms",
        "Water and movement puzzles",
        "Puzzle vaults"
    };

    @Override
    public void onInitialize() {
        TrapLibraryItems.initialize();
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("traplibrary")
                .executes(context -> {
                    context.getSource().sendSuccess(
                        () -> Component.literal("Trap Library: use /traplibrary categories"),
                        false
                    );
                    context.getSource().sendSuccess(
                        () -> Component.literal("Blueprint catalog starter build. More in-game entries and GUI are planned."),
                        false
                    );
                    return 1;
                })
                .then(literal("categories").executes(context -> {
                    context.getSource().sendSuccess(
                        () -> Component.literal("Categories: " + String.join(" | ", CATEGORIES)),
                        false
                    );
                    return 1;
                }))
            )
        );
    }
}
