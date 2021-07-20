package com.discord.botname.commands.discord;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandHandler.Arguments;
import com.discord.botname.core.Command.CommandHandler.Command;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

public class ReloadPermissions extends Command {

    public ReloadPermissions(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        Main.getPermissions().reloadPermissions();

        event.getMessage().reply(Main.getTexts().getValue("cmd.reloadpermissions.text"))
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run ReloadPermissionsCommand", e);
            return null;
          });
    }
}