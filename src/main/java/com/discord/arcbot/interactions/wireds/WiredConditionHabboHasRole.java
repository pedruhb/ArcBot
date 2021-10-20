package com.discord.arcbot.interactions.wireds;

import com.discord.arcbot.core.UsersManager;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.items.interactions.wired.conditions.WiredConditionHabboHasEffect;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;

import java.sql.ResultSet;
import java.sql.SQLException;
import com.discord.arcbot.Main;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;

import java.util.Optional;

public class WiredConditionHabboHasRole extends WiredConditionHabboHasEffect{
    public WiredConditionHabboHasRole(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public WiredConditionHabboHasRole(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    @Override
    public boolean execute(RoomUnit roomUnit, Room room, Object[] stuff) {
        Habbo habbo = room.getHabbo(roomUnit);

        if (habbo != null) {
            long discord = UsersManager.getDiscordByHabbo(habbo.getHabboInfo().getId());
            Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
            if(!serverOpt.isPresent()){
                habbo.whisper("Discord server error!", RoomChatMessageBubbles.ALERT);
                return false;
            }
            Server server = serverOpt.get();

            Optional<User> UserOpt = server.getMemberById(discord);
            if(!UserOpt.isPresent()){
                habbo.whisper("User is not on the server.");
                return false;
            }
            User user = UserOpt.get();

            Optional<Role> roleOpt = Main.getApi().getRoleById(this.effectId);
            if(!roleOpt.isPresent()){
                return false;
            }
            Role role = roleOpt.get();

            if(user.getRoles(server).contains(role)){
                return true;
            }
        }
        return false;
    }
}
