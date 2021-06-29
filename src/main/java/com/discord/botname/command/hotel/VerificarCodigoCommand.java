package com.discord.botname.command.hotel;

import com.discord.botname.Main;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import org.javacord.api.DiscordApiBuilder;

import java.util.Random;

public class VerificarCodigoCommand extends Command {

    public VerificarCodigoCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) {

        Random random = new Random();
        String codigoSecreto = "V"+random.nextInt(9999);

        gameClient.getHabbo().getHabboStats().cache.put("BOTVER", codigoSecreto);

        gameClient.getHabbo().whisper("Use o comando abaixo no canal de verificação", RoomChatMessageBubbles.ALERT);
        gameClient.getHabbo().whisper(";verificar "+codigoSecreto, RoomChatMessageBubbles.ALERT);
        return true;
    }
}
