package com.discord.arcbot;

import com.discord.arcbot.core.*;
import com.discord.arcbot.core.Catalogue.CatalogRoleManager;
import com.discord.arcbot.core.Command.CommandManagerConsole;
import com.discord.arcbot.core.Command.CommandManagerRcon;
import com.discord.arcbot.core.Command.CommandHandler.CommandTimeout;
import com.discord.arcbot.core.Command.CommandSlashHandler.SlashCommandHandler;
import com.discord.arcbot.core.Register.Register;
import com.discord.arcbot.core.WordFilter.WordFilter;
import com.discord.arcbot.interactions.InteractionsManager;
import com.discord.arcbot.logger.EmulatorLogger;
import com.discord.arcbot.logger.UserLogger;
import com.discord.arcbot.utils.ChannelCounter;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;

import org.javacord.api.DiscordApi;
import org.javacord.api.DiscordApiBuilder;
import org.javacord.api.entity.channel.Channel;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.util.logging.FallbackLoggerConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static ConfigurationManager config;
    private static TextsManager texts;
    private static CatalogRoleManager rolemanager;
    public static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
    public static DiscordApi api;
    public static WordFilter words;
    public static CommandTimeout timeout;
    public static String version = "1.2";
    public static com.discord.arcbot.core.Command.CommandHandler.CommandHandler commandHandler;

    @Override
    public boolean hasPermission(Habbo arg0, String arg1) {
        return false;
    }

    @Override
    public void onDisable() throws Exception {
    }

    @Override
    public void onEnable() throws Exception {

        Main.config = new ConfigurationManager();
        Main.texts = new TextsManager();

        FallbackLoggerConfiguration.setDebug((Main.getConfig().getValue("debug.enabled") == "1" ? true : false));
        FallbackLoggerConfiguration.setTrace((Main.getConfig().getValue("trace_log.enabled") == "1" ? true : false));
        
        /// Bot login
        api = new DiscordApiBuilder()
                .setToken(Main.getConfig().getValue("token", "0"))
                .setAllIntents()
                .login()
                .whenComplete((discordApi, throwable) -> {
                    if (throwable != null) {
                        LOGGER.error("[ArcBot] Exception while logging in to Discord", throwable);
                    }
                })
                .join();

        LOGGER.info(
                "[ArcBOT] You can invite me by using the following url: https://discord.com/api/oauth2/authorize?client_id="
                        + getApi().getClientId() + "&permissions=8&scope=bot%20applications.commands");

        /// Register events
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(INSTANCE, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new Register());
        Emulator.getPluginManager().registerEvents(INSTANCE, new EmulatorLogger());
        Emulator.getPluginManager().registerEvents(INSTANCE, new UserLogger());
        Emulator.getPluginManager().registerEvents(INSTANCE, new ChannelCounter());

        Main.rolemanager = new CatalogRoleManager();
        Main.words = new WordFilter();
        Main.timeout = new CommandTimeout();
        /// ConsoleCommand Handler
        new CommandManagerConsole().Handle();
        /// Slash Command Handler
        new SlashCommandHandler().start();

        getApi().addServerJoinListener(event -> LOGGER.info("Joined server " + event.getServer().getName()));
        getApi().addServerLeaveListener(event -> LOGGER.info("Left server " + event.getServer().getName()));

        getPermissions().loadPermissions();

        /// Activity
        ActivityManager.instance().load();
        ActivityManager.instance().startTask();
    }

    @EventHandler
    public void onRconServerLoad(EmulatorLoadedEvent event) {
        /// RCON Handler
        new CommandManagerRcon().Handle();
    }

    @EventHandler
    public void onLoadItemsManager(EmulatorLoadItemsManagerEvent event) {
        new InteractionsManager().Handle();
    }

    public static ConfigurationManager getConfig() {
        return config;
    }

    public static TextsManager getTexts() {
        return texts;
    }

    public static CatalogRoleManager getRoleManager() {
        return rolemanager;
    }

    public static com.discord.arcbot.core.Command.CommandHandler.CommandHandler getCommandHandler() {
        return commandHandler;
    }

    public static CommandTimeout getTimeout() {
        return timeout;
    }

    public static DiscordApi getApi() {
        return api;
    }

    public static WordFilter getWordFilter() {
        return words;
    }

    public static PermissionsManager getPermissions() {
        return PermissionsManager.cache();
    }

    public static void sendChannelMessage(String channelId, String message) {
        Optional<Channel> channelOpt = Main.getApi().getChannelById(channelId);
        if (!channelOpt.isPresent())
            return;
        Channel channel = channelOpt.get();
        Optional<ServerTextChannel> stxOpt = channel.asServerTextChannel();
        if (!stxOpt.isPresent())
            return;
        ServerTextChannel serverTextChannel = stxOpt.get();
        serverTextChannel.sendMessage(message);
    }

    public static void sendChannelMessage(String channelId, EmbedBuilder embed) {
        Optional<Channel> channelOpt = Main.getApi().getChannelById(channelId);
        if (!channelOpt.isPresent())
            return;
        Channel channel = channelOpt.get();
        Optional<ServerTextChannel> stxOpt = channel.asServerTextChannel();
        if (!stxOpt.isPresent())
            return;
        ServerTextChannel serverTextChannel = stxOpt.get();
        serverTextChannel.sendMessage(embed);
    }

    public static Server getServer() {
        Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
        if (!serverOpt.isPresent())
            return null;
        return serverOpt.get();
    }

}
