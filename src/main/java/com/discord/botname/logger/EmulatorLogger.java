package com.discord.botname.logger;

import com.discord.botname.Main;
import com.discord.botname.core.CommandManagerHotel;
import com.discord.botname.utils.ChannelCounter;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorStartShutdownEvent;
import com.eu.habbo.plugin.events.emulator.EmulatorStoppedEvent;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemSoldEvent;
import com.eu.habbo.plugin.events.users.UserDisconnectEvent;
import com.eu.habbo.plugin.events.users.UserExecuteCommandEvent;
import com.eu.habbo.plugin.events.users.UserLoginEvent;
import com.eu.habbo.plugin.events.users.UserTalkEvent;
import com.eu.habbo.plugin.events.users.catalog.UserCatalogItemPurchasedEvent;
import org.javacord.api.entity.channel.Channel;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;

public class EmulatorLogger implements EventListener {

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
        CommandManagerHotel.checkDatabase();
        CommandManagerHotel.Handle();
        if(Main.getConfig().getValue("log_emulator_channel_id").length() > 15) {
            String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date(Instant.now().getEpochSecond() * 1000L));
            Main.sendChannelMessage(Main.getConfig().getValue("log_emulator_channel_id"), Main.getTexts().getValue("log_started_message").replace("%DATE%", date));
        }
        ChannelCounter.Start();
    }
    @EventHandler
    public static void onEmulatorStopped(EmulatorStartShutdownEvent event) throws Exception {
        Main.LOGGER.info("[ArcBot] Stopping...");
        if(Main.getConfig().getValue("log_emulator_channel_id").length() > 15) {
            String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date(Instant.now().getEpochSecond() * 1000L));
            Main.sendChannelMessage(Main.getConfig().getValue("log_emulator_channel_id"), Main.getTexts().getValue("log_stopped_message").replace("%DATE%", date));
        }
        Main.getApi().disconnect();
    }

}