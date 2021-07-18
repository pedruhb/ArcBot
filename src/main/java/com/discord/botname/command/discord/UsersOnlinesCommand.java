package com.discord.botname.command.discord;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;



public class UsersOnlinesCommand extends Command {

    public UsersOnlinesCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {
        event.getMessage().reply(Main.getTexts().getValue("cmd.userson.text").replace("%ONLINES%", Integer.toString(Emulator.getGameEnvironment().getHabboManager().getOnlineCount())).replace("%ROOMS%", Integer.toString(Emulator.getGameEnvironment().getRoomManager().getActiveRooms().size())))
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run UsersOnlinesCommand", e);
            return null;
          });
    }
}