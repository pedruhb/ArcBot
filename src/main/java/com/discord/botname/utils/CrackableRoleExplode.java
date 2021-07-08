package com.discord.botname.utils;

import com.discord.botname.core.UsersManager;
import com.discord.botname.interactions.InteractionDiscordRole;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.rooms.items.RemoveFloorItemComposer;

public class CrackableRoleExplode implements Runnable {
    private final Room room;
    private final InteractionDiscordRole habboItem;
    private final Habbo habbo;
    private final Long roleId;
    public CrackableRoleExplode(Room room, InteractionDiscordRole item, Habbo habbo, Long roleId) {
        this.room = room;
        this.habboItem = item;
        this.habbo = habbo;
        this.roleId = roleId;
    }

    @Override
    public void run() {
        if (this.habboItem.getRoomId() == 0) {
            return;
        }

            this.room.removeHabboItem(this.habboItem);
            this.room.sendComposer(new RemoveFloorItemComposer(this.habboItem, true).compose());
            this.habboItem.setRoomId(0);
            Emulator.getGameEnvironment().getItemManager().deleteItem(this.habboItem);
        
        boolean rewardRole = UsersManager.GiveRole(this.habbo.getHabboInfo().getId(), this.roleId);

        if (rewardRole) {
            this.habbo.whisper("Cargo resgatado com sucesso!");
        }else{
            this.habbo.whisper("Não foi possivel resgatar este cargo!");
        }
    }
}
