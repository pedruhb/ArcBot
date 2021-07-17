package com.discord.botname.command.discord;

import java.awt.Color;
import java.util.Map;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;
import java.time.Instant;

public class RoomsCommand extends Command {

    public RoomsCommand() {
        super(Main.getTexts().getValue("cmd.rooms.keys").split(";"), "", Main.getTexts().getValue("cmd.rooms.keys"));
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
        EmbedBuilder rooms = new EmbedBuilder()
        .setColor(Color.orange)
        .setTitle(Main.getTexts().getValue("cmd.rooms.title"))
        .setTimestamp(Instant.now());

        for (Room room : Emulator.getGameEnvironment().getRoomManager().getTopRatedRooms(10)) {
            if(room.getCurrentHabbos().size() > 0){

                rooms.addInlineField(room.getName(), String.valueOf(room.getCurrentHabbos().size()));
            }
        
    }
    event.getMessage().reply(rooms).exceptionally(e -> {
        Main.LOGGER.error("unable to run RoomsCommand", e);
        return null;
      });
}
}