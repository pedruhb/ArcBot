package com.discord.botname.commands.hotel;

import com.discord.botname.Main;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;

public class ReloadBotCommand extends Command {

    public ReloadBotCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) {
        Main.getConfig().reload();
        Main.getTexts().reload();
        Main.getPermissions().reloadPermissions();
        gameClient.getHabbo().whisper(Main.getTexts().getValue("generic.success"), RoomChatMessageBubbles.ALERT);
        return true;
    }
}
