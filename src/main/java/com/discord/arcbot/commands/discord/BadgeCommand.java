package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;
import com.eu.habbo.habbohotel.users.HabboManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BadgeCommand extends Command {

    public BadgeCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        if (args.size() == 1) {
           event.getMessage().reply(Emulator.getTexts().getValue("commands.error.cmd_badge.forgot_username")).join();
            return;
        }
        if (args.size() == 2) {
            event.getMessage().reply(Emulator.getTexts().getValue("commands.error.cmd_badge.forgot_badge").replace("%user%", args.get(1))).join();
            return;
        }

        if (args.size() == 3) {
            Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(args.get(1));

            if (habbo != null) {
                if (habbo.addBadge(args.get(2))) {
                    event.getMessage().reply(Emulator.getTexts().getValue("commands.succes.cmd_badge.given").replace("%user%", args.get(1)).replace("%badge%", args.get(2))).join();
                    } 
                    else {
                        event.getMessage().reply(Emulator.getTexts().getValue("commands.error.cmd_badge.already_owned").replace("%user%", args.get(1)).replace("%badge%", args.get(2))).join();

                          }

                return;
            } else {
                HabboInfo habboInfo = HabboManager.getOfflineHabboInfo(args.get(1));

                if (habboInfo == null) {
                    event.getMessage().reply(Emulator.getTexts().getValue("commands.error.cmd_badge.unknown_user")).join();
                    return;
                }

                try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
                    boolean found;

                    try (PreparedStatement statement = connection.prepareStatement("SELECT `badge_code` FROM `users_badges` WHERE `user_id` = ? AND `badge_code` = ? LIMIT 1")) {
                        statement.setInt(1, habboInfo.getId());
                        statement.setString(2, args.get(1));                        try (ResultSet set = statement.executeQuery()) {
                            found = set.next();
                        }
                    }

                    if (found) {
                        event.getMessage().reply(Emulator.getTexts().getValue("commands.error.cmd_badge.already_owns").replace("%user%", args.get(1)).replace("%badge%", args.get(2))).join();
                        return;
                    } else {
                        try (PreparedStatement statement = connection.prepareStatement("INSERT INTO users_badges (`id`, `user_id`, `slot_id`, `badge_code`) VALUES (null, ?, 0, ?)")) {
                            statement.setInt(1, habboInfo.getId());
                            statement.setString(2, args.get(2));
                            statement.execute();
                        }
                        event.getMessage().reply(Emulator.getTexts().getValue("commands.succes.cmd_badge.given").replace("%user%", args.get(1)).replace("%badge%", args.get(2))).join();
                        
                       return;
                    }
                } catch (SQLException e) {
                    Main.LOGGER.error("Caught SQL exception", e);
                }
            }
        }

        return;
    }
}