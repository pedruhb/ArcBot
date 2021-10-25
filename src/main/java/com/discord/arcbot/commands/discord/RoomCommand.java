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

public class RoomCommand extends Command {

    public RoomCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
      
       String roomname = event.getMessageContent().replaceFirst(args.get(0), "");
        Room room = Emulator.getGameEnvironment().getRoomManager().getRoomsWithName(roomname).get(1);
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