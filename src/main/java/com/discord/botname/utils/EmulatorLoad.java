package com.discord.botname.utils;

import com.discord.botname.core.PermissionsManager;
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

        //// Register Texts
        Main.getTexts().register("cmd.userson.text", "The hotel currently has %ONLINES% users in %ROOMS% rooms.");

        /// Register Configs
        Main.getConfig().register("debug.enabled", "0");
        Main.getConfig().register("token", "YOURDISCORDTOKENHERE");
        Main.getConfig().register("status_channel", "YOURSTATUSCHANNELID");
        Main.getConfig().register("prefix", ";");

        /// Register Permissions
        Main.getPermissions().registerPermission("cmd_userson", "1");


        Extras.Start();
        Main.LOGGER.info("[ArcBot] was successfully loaded!");
    }
}
