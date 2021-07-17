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

public class RoomCommand extends Command {

    public RoomCommand() {
        super(Main.getTexts().getValue("cmd.room.keys").split(";"), Main.getTexts().getValue("cmd.room.syntax"), Main.getTexts().getValue("cmd.room.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
        Room room = Emulator.getGameEnvironment().getRoomManager().getRoomsWithName(args.get(1)).get(1);
        if(room != null){
        EmbedBuilder rooms = new EmbedBuilder()
        .setColor(Color.orange)
        .setTitle(Main.getTexts().getValue("cmd.room.title"))
        .setTimestamp(Instant.now())
        .setUrl(Main.getConfig().getValue("hotel_room_url").replace("%ROOMID%", String.valueOf(room.getId())))
        .setThumbnail(Main.getConfig().getValue("room_thumbnail_url").replace("%ROOMID%", String.valueOf(room.getId())))
        .addField(Main.getTexts().getValue("cmd.room.nome"), room.getName())
        .addField(Main.getTexts().getValue("cmd.room.desc"), room.getDescription(), true)
        .addField(Main.getTexts().getValue("cmd.room.usuarios"), room.getUserCount() + "/" + room.getUsersMax(), true)
        .addField(Main.getTexts().getValue("cmd.room.dono"), room.getOwnerName());
        
    
    event.getMessage().reply(rooms).exceptionally(e -> {
        Main.LOGGER.error("unable to run RoomCommand", e);
        return null;
      });
    }else{
        event.getMessage().reply(Emulator.getTexts().getValue("cmd.room.error")).exceptionally(e -> {
            Main.LOGGER.error("unable to run RoomCommand", e);
            return null;
          });
    }
}
}