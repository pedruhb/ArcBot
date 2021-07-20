package com.discord.botname.core.Register;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandHandler.CommandHandler;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;

import java.io.IOException;

public class Register implements EventListener {
    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws IOException {

        TextsDiscord.register();
        TextsHotel.register();
        Settings.register();
        Permissions.register();

        Main.commandHandler = new CommandHandler(Main.getApi(), Main.getConfig().getValue("prefix", ";"));

        Main.LOGGER.info("[ArcBot] was successfully loaded!");
    }
}
