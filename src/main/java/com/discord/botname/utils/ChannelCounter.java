package com.discord.botname.utils;
import com.eu.habbo.Emulator;
import com.discord.botname.Main;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemOfferedEvent;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemSoldEvent;
import com.eu.habbo.plugin.events.users.UserDisconnectEvent;
import com.eu.habbo.plugin.events.users.UserLoginEvent;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.channel.ServerVoiceChannel;
import org.javacord.api.entity.channel.ServerVoiceChannelUpdater;
import org.javacord.api.entity.channel.VoiceChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.util.logging.ExceptionLogger;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class ChannelCounter implements EventListener {

    static Integer lastUsersTry = 0;
    static Integer lastMarketplaceTry = 0;

    public static void updateChannel(Server server, long channelId, String newName) {
        ServerVoiceChannel channel = server.getVoiceChannelById(channelId).get();
        new ServerVoiceChannelUpdater(channel)
                .setName(newName)
                .update();
    }

    /* Onlines Counter */
    @EventHandler
    public static void onLogin(UserLoginEvent event) throws IOException {
        if(Main.getConfig().getValue("count_user_channel_id").length() > 15) {

            if(Emulator.getIntUnixTimestamp() < (lastUsersTry+10)) return;

        Optional<Server> serverOpt = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id")));
        if(!serverOpt.isPresent()) return;
        Server server = serverOpt.get();
        String UserCount = Main.getTexts().getValue("usercount_text").replace("%COUNT%", String.valueOf(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()));
            if(server != null || UserCount != null)
            updateChannel(server, Long.valueOf(Main.getConfig().getValue("count_user_channel_id")), UserCount);
            lastUsersTry = Emulator.getIntUnixTimestamp();
        }
    }
    @EventHandler
    public static void onDisconnect(UserDisconnectEvent event) {
        if(Main.getConfig().getValue("count_user_channel_id").length() > 15) {

            if(Emulator.getIntUnixTimestamp() < (lastUsersTry+10)) return;

            Optional<Server> serverOpt = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id")));
            if(!serverOpt.isPresent()) return;
            Server server = serverOpt.get();
            String UserCount = Main.getTexts().getValue("usercount_text").replace("%COUNT%", ""+Emulator.getGameEnvironment().getHabboManager().getOnlineCount());
                if(server != null || UserCount != null)
                updateChannel(server, Long.valueOf(Main.getConfig().getValue("count_user_channel_id")), UserCount);
                lastUsersTry = Emulator.getIntUnixTimestamp();
        }
    }

    /* Marketplace Counter */
    @EventHandler
    public static void MarketPlaceItemSoldLog(MarketPlaceItemSoldEvent event) {
        if(Main.getConfig().getValue("count_marketplace_channel_id").length() > 15) {

            if(Emulator.getIntUnixTimestamp() < (lastMarketplaceTry+10)) return;

            Optional<Server> serverOpt = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id")));
            if(!serverOpt.isPresent()) return;
            Server server = serverOpt.get();
            String MarketplaceCount = Main.getTexts().getValue("marketplacecount_text").replace("%COUNT%", ""+Integer.valueOf(MarketplaceitemsOnSale()+1));
            if(server != null || MarketplaceCount != null)
                updateChannel(server, Long.valueOf(Main.getConfig().getValue("count_marketplace_channel_id")), MarketplaceCount);
            lastMarketplaceTry = Emulator.getIntUnixTimestamp();
        }
    }

    @EventHandler
    public static void MarketPlaceItemOfferedLog(MarketPlaceItemOfferedEvent event) {
        if(Main.getConfig().getValue("count_marketplace_channel_id").length() > 15) {

            if(Emulator.getIntUnixTimestamp() < (lastMarketplaceTry+10)) return;

            Optional<Server> serverOpt = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id")));
            if(!serverOpt.isPresent()) return;
            Server server = serverOpt.get();
            String MarketplaceCount = Main.getTexts().getValue("marketplacecount_text").replace("%COUNT%", ""+Integer.valueOf(MarketplaceitemsOnSale()+1));
            if(server != null || MarketplaceCount != null)
                updateChannel(server, Long.valueOf(Main.getConfig().getValue("count_marketplace_channel_id")), MarketplaceCount);
            lastMarketplaceTry = Emulator.getIntUnixTimestamp();
        }
    }

    public static int MarketplaceitemsOnSale() {
        int number = 0;
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT COUNT(*) as number, AVG(price) as avg FROM marketplace_items INNER JOIN items ON marketplace_items.item_id = items.id INNER JOIN items_base ON items.item_id = items_base.id WHERE state = 1 AND timestamp >= ?")) {
            statement.setInt(1, Emulator.getIntUnixTimestamp() - 172800);
            try (ResultSet set = statement.executeQuery()) {
                set.first();
                number = set.getInt("number");
            }
        } catch (SQLException e) {
            Main.LOGGER.error("Caught SQL exception", e);
        }

        return number;
    }

    /* Start counter */
    public static void Start() {
        if(Main.getConfig().getValue("count_marketplace_channel_id").length() > 15) {
            Optional<Server> serverOpt = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id")));
            if(!serverOpt.isPresent()) return;
            Server server = serverOpt.get();
            String MarketplaceCount = Main.getTexts().getValue("marketplacecount_text").replace("%COUNT%", ""+Integer.valueOf(MarketplaceitemsOnSale()+1));
            if(server != null || MarketplaceCount != null)
                updateChannel(server, Long.valueOf(Main.getConfig().getValue("count_marketplace_channel_id")), MarketplaceCount);
            lastMarketplaceTry = Emulator.getIntUnixTimestamp();
        }
    }

}
