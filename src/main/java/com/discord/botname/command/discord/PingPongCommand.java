package com.discord.botname.command.discord;

import com.discord.botname.Main;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

public class PingPongCommand extends Command {

    public PingPongCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        event.getMessage().reply(Main.getTexts().getValue("cmd.pingpong.text"))
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run PingPongCommand", e);
            return null;
          });
    }
}