
package com.nanu.traplibrary;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;

public class TrapLibraryClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) ->
            dispatcher.register(ClientCommands.literal("trapgui")
                .executes(command -> {
                    Minecraft.getInstance().gui.setScreen(
                        new TrapLibraryScreen()
                    );
                    return 1;
                })
            )
        );
    }
}
