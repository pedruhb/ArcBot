package com.discord.botname.command.discord;

import com.discord.botname.Main;

import com.discord.botname.core.PermissionsManager;
import com.discord.botname.core.Rank;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import xyz.cf4jc.Arguments;
import xyz.cf4jc.Command;

public class PingPongCommand extends Command {

    public PingPongCommand() {
        super(Main.getTexts().getValue("cmd.ping.key"), Main.getTexts().getValue("cmd.ping.key"), Main.getTexts().getValue("cmd.ping.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        if (!Main.hasPermission(user.getRoles(server), "cmd_ping")){
            event.getMessage().reply("Você não tem permissão para usar esse comando!");
            return;
        }

        channel.sendMessage("Pong!")
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run PingPongCommand", e);
            return null;
          });
    }
}