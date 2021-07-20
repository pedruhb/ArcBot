package com.discord.botname.commands.slash;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandSlashHandler.SlashCommandA;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogManager;
import org.javacord.api.entity.Icon;
import org.javacord.api.entity.message.MessageFlag;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.event.interaction.SlashCommandCreateEvent;

import java.awt.*;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class ServerIconSlashCommand extends SlashCommandA {

    public ServerIconSlashCommand(String name, String desc) {
        super(name, desc);
    }

    @Override
    public void execute(SlashCommandCreateEvent event) {

        Optional<Icon> iconOpt = Main.getServer().getIcon();
        if(iconOpt.isPresent()){
            Icon icon = iconOpt.get();
            event.getSlashCommandInteraction().createImmediateResponder()
                    .addEmbed(new EmbedBuilder().setColor(Color.decode(Main.getConfig().getValue("embed_color_hex"))).setImage(icon))
                    .setFlags(MessageFlag.EPHEMERAL)
                    .respond();
        } else {
            event.getSlashCommandInteraction().createImmediateResponder()
                    .setContent(Main.getTexts().getValue("cmd.servericon.error"))
                    .setFlags(MessageFlag.EPHEMERAL)
                    .respond();
        }

    }
}