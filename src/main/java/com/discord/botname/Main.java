package com.discord.botname;

import com.discord.botname.core.*;
import com.discord.botname.core.CommandHandler.Command;
import com.discord.botname.core.CommandHandler.CommandHandler;
import com.discord.botname.logger.EmulatorLogger;
import com.discord.botname.logger.UserLogger;

import org.javacord.api.DiscordApi;
import org.javacord.api.DiscordApiBuilder;
import org.javacord.api.entity.channel.Channel;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.util.logging.FallbackLoggerConfiguration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.discord.botname.utils.ChannelCounter;
import com.discord.botname.utils.Register.Register;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadItemsManagerEvent;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static ConfigurationManager config;
    private static TextsManager texts;
    private static CatalogRoleManager rolemanager;
    public static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
    public static DiscordApi api;
    public static CommandHandler commandHandler;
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

        /// Bot login
               api = new DiscordApiBuilder()
               .setToken(Main.getConfig().getValue("token"))
               .login()
               .whenComplete((discordApi, throwable) -> {
                   if (throwable != null) {
                       LOGGER.error("[ArcBot] Exception while logging in to Discord", throwable);
                   }
               })
               .join();

        LOGGER.info("[ArcBOT] You can invite me by using the following url: " + getApi().createBotInvite());

        /// Register events
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(INSTANCE, this);
        Emulator.getPluginManager().registerEvents(INSTANCE, new Register());
        Emulator.getPluginManager().registerEvents(INSTANCE, new EmulatorLogger());
        Emulator.getPluginManager().registerEvents(INSTANCE, new UserLogger());
        Emulator.getPluginManager().registerEvents(INSTANCE, new ChannelCounter());

        Main.rolemanager = new CatalogRoleManager();

        /// Check debug
        if(Main.getConfig().getBoolean("debug.enabled")) FallbackLoggerConfiguration.setDebug(true);

        /// ConsoleCommand Handler
        new CommandManagerConsole().Handle();

        getApi().addServerJoinListener(event -> LOGGER.info("Joined server " + event.getServer().getName()));
        getApi().addServerLeaveListener(event -> LOGGER.info("Left server " + event.getServer().getName()));

    }

    @EventHandler
    public void onLoadItemsManager(EmulatorLoadItemsManagerEvent event)
    {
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

    public static CommandHandler getCommandHandler() {
        return commandHandler;
    }

    public static DiscordApi getApi() {
        return api;
    }

    public static void sendChannelMessage(String channelId, String message){
        Optional<Channel> channelOpt = Main.getApi().getChannelById(channelId);
        if(!channelOpt.isPresent()) return;
        Channel channel = channelOpt.get();
        Optional<ServerTextChannel> stxOpt = channel.asServerTextChannel();
        if(!stxOpt.isPresent()) return;
        ServerTextChannel serverTextChannel = stxOpt.get();
        serverTextChannel.sendMessage(message);
    }

    public static void sendChannelMessage(String channelId, EmbedBuilder embed){
        Optional<Channel> channelOpt = Main.getApi().getChannelById(channelId);
        if(!channelOpt.isPresent()) return;
        Channel channel = channelOpt.get();
        Optional<ServerTextChannel> stxOpt = channel.asServerTextChannel();
        if(!stxOpt.isPresent()) return;
        ServerTextChannel serverTextChannel = stxOpt.get();
        serverTextChannel.sendMessage(embed);
    }

    public static boolean checkPermission(User user, String permission) {

        Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
        if (!serverOpt.isPresent()) return false;
        Server server = serverOpt.get();
        List<Role> role = user.getRoles(server);

        for (int i = 0; i<user.getRoles(server).size(); i++) {
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT "+permission+" FROM bot_permissions WHERE id = ?")) {
                statement.setLong(1, role.get(i).getId());
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        if (set.getInt(permission) == 1) return true;
                    }
                }
            } catch (SQLException e) {
                LOGGER.error("Caught SQL exception", e);
                return false;
            }
        }
        return false;
    }

}
