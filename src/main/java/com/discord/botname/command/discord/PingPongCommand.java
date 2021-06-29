package com.discord.botname.command.discord;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import org.javacord.api.util.logging.ExceptionLogger;
import xyz.cf4jc.Arguments;
import xyz.cf4jc.Command;

public class PingPongCommand extends Command {

    public PingPongCommand() {
        super("ping", "ping", "sends the pong.");
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {
        channel.sendMessage("Pong!")
        .exceptionally(ExceptionLogger.get());
    }

}
