package com.discord.botname.commands.hotel;

import com.discord.botname.Main;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;

import java.util.Random;

public class VerificarCodigoCommand extends Command {

    public VerificarCodigoCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) {

        Random random = new Random();
        Integer codigoSecreto = random.nextInt(9999);

        gameClient.getHabbo().getHabboStats().cache.put("BOTVER", codigoSecreto);

        gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verifycode.ok"), RoomChatMessageBubbles.ALERT);
        gameClient.getHabbo().whisper(";verificar "+codigoSecreto, RoomChatMessageBubbles.ALERT);
        return true;
    }
}
