package com.discord.botname.utils;

import com.discord.botname.Main;
import com.discord.botname.command.discord.UsersOnlinesCommand;
import com.eu.habbo.Emulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.javacord.api.DiscordApi;
import org.javacord.api.DiscordApiBuilder;
import org.javacord.api.util.logging.FallbackLoggerConfiguration;
import xyz.cf4jc.CommandHandler;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

public class Extras {

    private static final Logger LOGGER = LoggerFactory.getLogger(Extras.class);

    public static void Start() {
            if(Main.getConfig().getBoolean("debug.enabled"))
    FallbackLoggerConfiguration.setDebug(true);

            System.out.println("Token: "+Main.getConfig().getValue("token"));

    DiscordApi api = new DiscordApiBuilder().setToken(Main.getConfig().getValue("token")).login().join();
    LOGGER.info("[BOTNAME] You can invite me by using the following url: " + api.createBotInvite());

    CommandHandler registry = new CommandHandler(api, Main.getConfig().getValue("prefix"));
    registry.registerCommand(new UsersOnlinesCommand());
    String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date(Instant.now().getEpochSecond() * 1000L));

    api.getChannelById(Main.getConfig().getInt("status_channel")).get().asServerTextChannel().get().
            sendMessage(Main.getTexts().getValue("started").replace("%DATA%", date));
    
    api.addServerJoinListener(event -> LOGGER.info("Joined server " + event.getServer().getName()));
    api.addServerLeaveListener(event -> LOGGER.info("Left server " + event.getServer().getName()));
    
}

}