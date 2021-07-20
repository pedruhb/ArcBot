package com.discord.botname.commands.slash;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandSlashHandler.SlashCommandA;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogManager;
import org.javacord.api.entity.message.MessageFlag;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.event.interaction.SlashCommandCreateEvent;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class AboutSlashCommand extends SlashCommandA {

    public AboutSlashCommand(String name, String desc) {
        super(name, desc);
    }

    @Override
    public void execute(SlashCommandCreateEvent event) {

        int seconds = Emulator.getIntUnixTimestamp() - Emulator.getTimeStarted();
        int day = (int) TimeUnit.SECONDS.toDays(seconds);
        long hours = TimeUnit.SECONDS.toHours(seconds) - (day * 24);
        long minute = TimeUnit.SECONDS.toMinutes(seconds) - (TimeUnit.SECONDS.toHours(seconds) * 60);
        long second = TimeUnit.SECONDS.toSeconds(seconds) - (TimeUnit.SECONDS.toMinutes(seconds) * 60);

        EmbedBuilder embed = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle(Main.getTexts().getValue("cmd.about.statistics"))
                .addInlineField(Main.getTexts().getValue("cmd.about.onlines"), String.valueOf(Emulator.getGameEnvironment().getHabboManager().getOnlineCount()))
                .addInlineField(Main.getTexts().getValue("cmd.about.rooms"), String.valueOf(Emulator.getGameEnvironment().getRoomManager().getActiveRooms().size()))
                .addInlineField(Main.getTexts().getValue("cmd.about.shop"),  Main.getTexts().getValue("cmd.about.shop.text").replace("%paginas%", String.valueOf(Emulator.getGameEnvironment().getCatalogManager().catalogPages.size())).replace("%items%", String.valueOf(CatalogManager.catalogItemAmount)))
                .addInlineField(Main.getTexts().getValue("cmd.about.ram"), (Emulator.getRuntime().totalMemory() - Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "/" + (Emulator.getRuntime().freeMemory()) / (1024 * 1024) + "MB")
                .addInlineField(Main.getTexts().getValue("cmd.about.cpu"), String.valueOf(Emulator.getRuntime().availableProcessors()))
                .addInlineField(Main.getTexts().getValue("cmd.about.totalmemory"), Emulator.getRuntime().maxMemory() / (1024 * 1024) + "MB")
                .addField(Main.getTexts().getValue("cmd.about.uptime"), day + (day > 1 ? " days, " : " day, ") + hours + (hours > 1 ? " hours, " : " hour, ") + minute + (minute > 1 ? " minutes, " : " minute, ") + second + (second > 1 ? " seconds!" : " second!"));


        event.getSlashCommandInteraction().createImmediateResponder()
                .addEmbed(embed)
                .setFlags(MessageFlag.EPHEMERAL)
                .respond();

    }
}