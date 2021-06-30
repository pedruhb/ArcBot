package com.discord.botname;

import com.discord.botname.core.*;
import com.discord.botname.logger.UserLogger;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorStoppedEvent;

import org.javacord.api.DiscordApi;
import org.javacord.api.DiscordApiBuilder;
import org.javacord.api.util.logging.FallbackLoggerConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.discord.botname.utils.ChannelCounter;
import com.discord.botname.utils.Register;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static ConfigurationManager config;
    private static TextsManager texts;
    private static PermissionsManager permission;
    public static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
    public static DiscordApi api;

    @Override
    public boolean hasPermission(Habbo arg0, String arg1) {
        return false;
    }
    
    @Override
    public void onDisable() throws Exception {
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
        CommandManagerHotel.checkDatabase();
        CommandManagerHotel.Handle();
        /// Emulator started message
        if(Main.getConfig().getValue("log_emulator_channel_id").length() > 15) {
            String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date(Instant.now().getEpochSecond() * 1000L));
            getApi().getChannelById(Main.getConfig().getValue("log_emulator_channel_id")).get().asServerTextChannel().get().
                    sendMessage(Main.getTexts().getValue("started_message").replace("%DATE%", date));
        }
    }
    @EventHandler
    public static void onEmulatorStopped(EmulatorStoppedEvent event) throws Exception {
      LOGGER.info("[ArcBot] Stopping..."); 
        Main.getApi().disconnect();
        /// Emulator started message
        if(Main.getConfig().getValue("log_emulator_channel_id").length() > 15) {
            String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date(Instant.now().getEpochSecond() * 1000L));
            getApi().getChannelById(Main.getConfig().getValue("log_emulator_channel_id")).get().asServerTextChannel().get().
                    sendMessage(Main.getTexts().getValue("stopped_message").replace("%DATE%", date));
        }
    }
    @Override
    public void onEnable() throws Exception {

        /// Register class
        Main.config = new ConfigurationManager();
        Main.texts = new TextsManager();
        Main.permission = new PermissionsManager();
        INSTANCE = this;

        /// Register events
        Emulator.getPluginManager().registerEvents(INSTANCE, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new Register());
        Emulator.getPluginManager().registerEvents(INSTANCE, new UserLogger());
        Emulator.getPluginManager().registerEvents(INSTANCE, new ChannelCounter());

        /// Check debug
        if(Main.getConfig().getBoolean("debug.enabled")) FallbackLoggerConfiguration.setDebug(true);

        /// Bot login
        api = new DiscordApiBuilder().setToken(Main.getConfig().getValue("token")).login().join();

        LOGGER.info("[ArcBOT] You can invite me by using the following url: " + getApi().createBotInvite());

        /// Command Handler
        new CommandManagerDiscord().Handle();

        /// ConsoleCommand Handler
        new CommandManagerConsole().Handle();


        getApi().addServerJoinListener(event -> LOGGER.info("Joined server " + event.getServer().getName()));
        getApi().addServerLeaveListener(event -> LOGGER.info("Left server " + event.getServer().getName()));
             }

    public static ConfigurationManager getConfig() {
        return config;
    }

    public static TextsManager getTexts() {
        return texts;
    }

    public static PermissionsManager getPermissions() {
        return permission;
    }

    public static DiscordApi getApi() {
        return api;
    }

}
