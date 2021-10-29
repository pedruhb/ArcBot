package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.awt.*;
import java.time.Instant;
import java.util.List;

public class RoomsCommand extends Command {

    public RoomsCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
        List<Room> roomlist = Emulator.getGameEnvironment().getRoomManager().getTopRatedRooms(10);
        if(roomlist.size() == 0){
            event.getMessage().reply(Main.getTexts().getValue("cmd.rooms.none")).join();
            return;
        }

              EmbedBuilder rooms = new EmbedBuilder()
        .setColor(Color.orange)
        .setTitle(Main.getTexts().getValue("cmd.rooms.title"))
        .setTimestamp(Instant.now());

        for (Room room : roomlist) {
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