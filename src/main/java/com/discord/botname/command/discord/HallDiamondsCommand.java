package com.discord.botname.command.discord;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HallDiamondsCommand extends Command {

    public HallDiamondsCommand() {
        super(Main.getTexts().getValue("cmd.halldiamonds.keys").split(";"), Main.getTexts().getValue("cmd.halldiamonds.key"), Main.getTexts().getValue("cmd.halldiamonds.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        EmbedBuilder embed = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle(Main.getTexts().getValue("hall.diamonds.title"));

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT users.username, users_currency.amount FROM users, users_currency WHERE users_currency.type = 5 AND users.id = users_currency.user_id AND users.rank IN ("+ Main.getConfig().getValue("hall_allowed_ranks")+") ORDER BY users_currency.amount DESC LIMIT "+Main.getConfig().getValue("hall_limit"))) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    embed.addInlineField(set.getString("username"), set.getString("amount")+" "+Main.getTexts().getValue("currency.diamonds.name"));
                }
            }
        } catch (SQLException e) {
          
            Main.LOGGER.error("unable to run HallDiamondsCommand", e);
            
        }

        channel.sendMessage(embed).exceptionally(e -> {
            Main.LOGGER.error("unable to run HallDiamondsCommand", e);
            return null;
          });

    }
}