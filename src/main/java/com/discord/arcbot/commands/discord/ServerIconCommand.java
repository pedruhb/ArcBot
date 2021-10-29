package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;

import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.Icon;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.awt.*;
import java.util.Optional;

public class ServerIconCommand extends Command {

    public ServerIconCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
       Optional<Icon> iconOpt = server.getIcon();
        if(iconOpt.isPresent()){
            Icon icon = iconOpt.get();
            event.getMessage().reply(new EmbedBuilder().setColor(Color.decode(Main.getConfig().getValue("embed_color_hex"))).setImage(icon));
        } else {
            event.getMessage().reply(Main.getTexts().getValue("cmd.servericon.error"));
        }
    }
}