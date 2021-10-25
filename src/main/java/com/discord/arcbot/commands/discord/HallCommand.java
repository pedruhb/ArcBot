package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;

import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.MessageBuilder;
import org.javacord.api.entity.message.component.ActionRow;
import org.javacord.api.entity.message.component.Button;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import org.javacord.api.interaction.MessageComponentInteraction;

import java.awt.*;

public class HallCommand extends Command {

    public HallCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {


     new MessageBuilder()
        .setEmbed(new EmbedBuilder()
                .setTitle("Hall da Fama")
                .setDescription("Qual hall você deseja ver?")
                .setColor(Color.BLUE)
        )
        .addComponents(
                ActionRow.of(
                        Button.primary("hall-diamantes", "Diamantes"),
                        Button.success("hall-eventos", "Eventos"),
                        Button.danger("hall-gotw", "Gotw")
                )
        )
        .send(channel).join();
        Main.getApi().addMessageComponentCreateListener(click -> {
            MessageComponentInteraction messageComponentInteraction = click.getMessageComponentInteraction();
            String customId = messageComponentInteraction.getCustomId();
        
            switch (customId) {
                case "hall-diamantes":
                    messageComponentInteraction.createImmediateResponder()
                            .setContent("You clicked a button!")
                            .respond();
                    break;
                case "hall-eventos":
                messageComponentInteraction.createImmediateResponder()
                .setContent("You clicked a button!")
                .respond();
                    break;
                case "hall-gotw":
                messageComponentInteraction.createImmediateResponder()
                .setContent("You clicked a button!")
                .respond();
                    break;
            }
        });
    }
}