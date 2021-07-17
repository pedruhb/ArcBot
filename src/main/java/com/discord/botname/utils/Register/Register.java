package com.discord.botname.utils.Register;

import com.discord.botname.Main;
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

        Main.LOGGER.info("[ArcBot] was successfully loaded!");
    }
}
