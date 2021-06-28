package com.discord.botname.utils;

import com.eu.habbo.Emulator;
import com.discord.botname.Main;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.discord.botname.utils.Extras;

import java.io.IOException;

public class EmulatorLoad implements EventListener {
    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws IOException {
        Emulator.getTexts().register("botname.usersonlines", "The hotel currently has %ONLINES% users in %ROOMS% rooms.");
        Emulator.getConfig().register("botname.debug.enabled", "0");
        Emulator.getConfig().register("botname.token", "YOURDISCORDTOKENHERE");
        Emulator.getConfig().register("botname.status_channel", "YOURSTATUSCHANNELID");
        Emulator.getConfig().register("botname.prefix", ";");
        Extras.Start();

        //Emulator.getPluginManager().registerEvents(Main.INSTANCE, new Example());

        Main.LOGGER.info("[BOTNAME] was successfully loaded!");
    }
}
