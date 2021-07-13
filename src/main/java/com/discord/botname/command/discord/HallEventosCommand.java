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

public class HallEventosCommand extends Command {

    public HallEventosCommand() {
        super(Main.getTexts().getValue("cmd.hallevents.keys").split(";"), Main.getTexts().getValue("cmd.halleventos.key"), Main.getTexts().getValue("cmd.halleventos.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        EmbedBuilder embed = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle(Main.getTexts().getValue("hall.events.title"));

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT username, game_level FROM users WHERE rank IN ("+ Main.getConfig().getValue("hall_allowed_ranks")+") ORDER BY game_level DESC LIMIT "+Main.getConfig().getValue("hall_limit"))) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    embed.addInlineField(set.getString("username"), set.getString("game_level")+" "+Main.getTexts().getValue("events.points.name"));
                }
            }
        } catch (SQLException e) {
            Main.LOGGER.error("unable to run HallEventosCommand", e);
        }

        channel.sendMessage(embed).exceptionally(e -> {
            Main.LOGGER.error("unable to run HallEventosCommand", e);
            return null;
          });

    }
}