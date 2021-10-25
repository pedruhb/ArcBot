package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;

import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

public class ReloadPermissions extends Command {

    public ReloadPermissions(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        Main.getPermissions().reloadPermissions();

        event.getMessage().reply(Main.getTexts().getValue("cmd.reloadpermissions.text"))
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run ReloadPermissionsCommand", e);
            return null;
          });
    }
}