package com.discord.botname.commands.discord;

import com.discord.botname.Main;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;
import org.javacord.api.entity.Icon;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.util.Optional;

public class ServerIconCommand extends Command {

    public ServerIconCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {

        Optional<Icon> iconOpt = server.getIcon();

        if(iconOpt.isPresent()){
            Icon icon = iconOpt.get();
            event.getMessage().reply(new EmbedBuilder().setImage(icon));
            return;
        } else {
            event.getMessage().reply("Não consegui obter o ícone desse servidor :(");
        }


    }
}