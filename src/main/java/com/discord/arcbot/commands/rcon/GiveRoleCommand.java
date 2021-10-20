package com.discord.arcbot.commands.rcon;

import com.eu.habbo.messages.rcon.RCONMessage;
import com.google.gson.Gson;

import java.util.Optional;

import com.discord.arcbot.Main;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;


public class GiveRoleCommand extends RCONMessage<GiveRoleCommand.JSONGiveRole> {
    public GiveRoleCommand() {
        super(JSONGiveRole.class);
    }

    public void handle(Gson gson, JSONGiveRole object) {
        this.status = 2;
        this.message = "Unknown state";
        Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
            if(!serverOpt.isPresent()){
                this.message = "Discord server error";
                this.status = 4;
                return;
            }
            Server server = serverOpt.get();

            Optional<User> UserOpt = server.getMemberById(object.discord_id);
            if(!UserOpt.isPresent()){
                this.message = "User is not on the server";
                this.status = 4;
                return;
            }
            User user = UserOpt.get();

            Optional<Role> roleOpt = Main.getApi().getRoleById(object.role);
            if(!roleOpt.isPresent()){
                this.message = "Role is invalid";
                this.status = 4;
                return;
            }
            Role role = roleOpt.get();

            if(user.getRoles(server).contains(role)){
                this.message = "User already has this role";
                this.status = 5;
                return;
            }
                if(object.nick.length() >= 1)
            user.updateNickname(server, object.nick, "[ArcBot] RCON COMMAND GIVEROLE");
            user.addRole(role, "[ArcBot] RCON COMMAND GIVEROLE");
            this.status = 1;
            this.message = "OK";
    }

    static class JSONGiveRole {
        long discord_id;

        long role;

        String nick;
    }
}
