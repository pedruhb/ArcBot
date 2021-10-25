package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class HallGotwCommand extends Command {

    public HallGotwCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        EmbedBuilder embed = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle(Main.getTexts().getValue("hall.gotw.title"));

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT users.username, users_currency.amount FROM users, users_currency WHERE users_currency.type = "+Main.getConfig().getValue("hall_gotw_id")+" AND users.id = users_currency.user_id AND users.rank IN ("+ Main.getConfig().getValue("hall_allowed_ranks")+") ORDER BY users_currency.amount DESC LIMIT "+Main.getConfig().getValue("hall_limit"))) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    embed.addInlineField(set.getString("username"), set.getString("amount")+" "+Main.getTexts().getValue("currency.gotws.name"));
                }
            }
        } catch (SQLException e) {
            Main.LOGGER.error("Unable to run HallGotwCommand", e);
        }

        event.getMessage().reply(embed)
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run HallGotwCommand", e);
            return null;
          });

    }
}