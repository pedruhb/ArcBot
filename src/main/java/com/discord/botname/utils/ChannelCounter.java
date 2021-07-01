package com.discord.botname.utils;
import com.eu.habbo.Emulator;
import com.discord.botname.Main;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.users.UserDisconnectEvent;
import com.eu.habbo.plugin.events.users.UserLoginEvent;

import org.javacord.api.entity.channel.VoiceChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.util.logging.ExceptionLogger;

import java.io.IOException;

public class ChannelCounter implements EventListener {

    public static void updateChannel(Server server, long channelId, String newName) {
        if(!server.getVoiceChannelById(channelId).isPresent()) return;
        VoiceChannel voiceChannel = server.getVoiceChannelById(channelId).get();
        if(!voiceChannel.asServerVoiceChannel().isPresent()) return;
        voiceChannel.asServerVoiceChannel().get().updateName(newName).thenAcceptAsync(
                vc -> { }).exceptionally(ExceptionLogger.get());
    }
    @EventHandler
    public static void onLogin(UserLoginEvent event) throws IOException {
        if(Main.getConfig().getValue("usercount_channel_id").length() > 15) {
        Server server = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id"))).get();
        String UserCount = Main.getTexts().getValue("usercount_text").replace("%COUNT%", String.valueOf(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()));
            if(server != null || UserCount != null)
            updateChannel(server, Long.valueOf(Main.getConfig().getValue("usercount_channel_id")), UserCount);
        }
    }
    @EventHandler
    public static void onDisconnect(UserDisconnectEvent event) {
        if(Main.getConfig().getValue("usercount_channel_id").length() > 15) {
            Server server = Main.getApi().getServerById(Long.valueOf(Main.getConfig().getValue("server_id"))).get();
            String UserCount = Main.getTexts().getValue("usercount_text").replace("%COUNT%", ""+Emulator.getGameEnvironment().getHabboManager().getOnlineCount());
                if(server != null || UserCount != null)
                updateChannel(server, Long.valueOf(Main.getConfig().getValue("usercount_channel_id")), UserCount);
                 }
    }
}
