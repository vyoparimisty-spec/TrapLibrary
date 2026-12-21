
package com.nanu.traplibrary;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;

public class TrapLibraryClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, buildContext) ->
            dispatcher.register(ClientCommands.literal("trapgui")
                .executes(context -> {
                    Minecraft client = Minecraft.getInstance();

                    client.execute(() ->
                        client.gui.setScreen(new TrapLibraryScreen())
                    );

                    return 1;
                })
            )
        );
    }
}
