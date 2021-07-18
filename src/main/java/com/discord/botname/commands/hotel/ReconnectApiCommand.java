package com.discord.botname.commands.hotel;

import com.discord.botname.Main;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import org.javacord.api.DiscordApiBuilder;

public class ReconnectApiCommand extends Command {

    public ReconnectApiCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) {
        Main.getApi().disconnect();
        Main.api = new DiscordApiBuilder()
                .setToken(Main.getConfig().getValue("token"))
                .setAllIntents()
                .login()
                .join();
        gameClient.getHabbo().whisper(Main.getTexts().getValue("generic.success"), RoomChatMessageBubbles.ALERT);
        return true;
    }
}
