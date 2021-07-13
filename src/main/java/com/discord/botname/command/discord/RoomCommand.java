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
        super(Main.getTexts().getValue("cmd.room.keys").split(";"), "room", "get a room");
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
        Room room = Emulator.getGameEnvironment().getRoomManager().getRoomsWithName(args.get(1)).get(1);
        if(room != null){
        EmbedBuilder rooms = new EmbedBuilder()
        .setColor(Color.orange)
        .setTitle("Informações do quarto")
        .setTimestamp(Instant.now())
        .setUrl("https://spacehotel.me/room/"+room.getId())
        .setThumbnail("https://spacehotel.me/thumbnails/"+ room.getId() + ".png")
        .addField("Nome:", room.getName())
        .addField("Descrição", room.getDescription(), true)
        .addField("Usuários:", room.getUserCount() + "/" + room.getUsersMax(), true)
        .addField("Dono: ", room.getOwnerName());
        
    
    event.getMessage().reply(rooms).exceptionally(e -> {
        Main.LOGGER.error("unable to run RoomCommand", e);
        return null;
      });
    }else{
        event.getMessage().reply("Não encontrei nenhum quarto com este nome.").exceptionally(e -> {
            Main.LOGGER.error("unable to run RoomCommand", e);
            return null;
          });
    }
}
}