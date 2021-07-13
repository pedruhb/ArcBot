package com.discord.botname.command.discord;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogManager;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class AboutCommand extends Command {

    public AboutCommand() {
        super(Main.getTexts().getValue("cmd.about.keys").split(";"), Main.getTexts().getValue("cmd.about.key"), Main.getTexts().getValue("cmd.about.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        int seconds = Emulator.getIntUnixTimestamp() - Emulator.getTimeStarted();
        int day = (int) TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - (day * 24);
        long minute = TimeUnit.SECONDS.toMinutes(seconds) - (TimeUnit.SECONDS.toHours(seconds) * 60);
        long second = TimeUnit.SECONDS.toSeconds(seconds) - (TimeUnit.SECONDS.toMinutes(seconds) * 60);

        EmbedBuilder embed = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle("Hotel Statistics")
                .addInlineField("Online Users", String.valueOf(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()))
                .addInlineField("Active Rooms", String.valueOf(Emulator.getGameEnvironment().getRoomManager().getActiveRooms().size()))
                .addInlineField("Shop",  Emulator.getGameEnvironment().getCatalogManager().catalogPages.size() + " pages and " + CatalogManager.catalogItemAmount + " items.")
                .addInlineField("RAM Usage", (Emulator.getRuntime().totalMemory() - Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "/" + (Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "MB")
                .addInlineField("CPU Cores", String.valueOf(Emulator.getRuntime().availableProcessors()))
                .addInlineField("Total Memory", Emulator.getRuntime().maxMemory() / (1024 * 1024) + "MB")
                .addField("Uptime", day + (day > 1 ? " days, " : " day, ") + hours + (hours > 1 ? " hours, " : " hour, ") + minute + (minute > 1 ? " minutes, " : " minute, ") + second + (second > 1 ? " seconds!" : " second!"));

        channel.sendMessage(embed).exceptionally(e -> {
            Main.LOGGER.error("unable to run AboutCommand", e);
            return null;
          });

    }
}