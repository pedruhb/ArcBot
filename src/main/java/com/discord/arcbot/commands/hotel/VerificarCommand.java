package com.discord.arcbot.commands.hotel;

import com.discord.arcbot.Main;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;

import java.util.Optional;
import java.util.Set;

public class VerificarCommand extends Command {

    public VerificarCommand(String permission, String[] keys) {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) {

        if (params.length >= 2) {

            Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
            if (!serverOpt.isPresent()) {
                gameClient.getHabbo().whisper("Discord server error!", RoomChatMessageBubbles.ALERT);
                return true;
            }
            Server server = serverOpt.get();

            Set<User> UsersWithName = server.getMembersByNameIgnoreCase(params[1]);

            if (UsersWithName.size() == 0) {
                gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verify.erroruser"));
                return true;
            }

            User user = null;

            for (User discord_user : UsersWithName) {
                System.out.println(discord_user.getName());
                user = discord_user;
            }

            if (user == null) {
                gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verify.erroruser"));
                return true;
            }

            Optional<Role> roleOpt = Main.getApi().getRoleById(Main.getConfig().getValue("verification_role_id"));
            if (!roleOpt.isPresent()) {
                gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verify.errorrole"));
                return true;
            }
            Role role = roleOpt.get();

            if (user.getRoles(server).contains(role)) {
                gameClient.getHabbo().whisper("Você já está verificado.");
                return true;
            }

            Optional<ServerTextChannel> channelOpt = Main.getApi()
                    .getServerTextChannelById(Main.getConfig().getValue("verification_channel_id"));
            if (!channelOpt.isPresent()) {
                gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verify.errorchannel"));
                return true;
            }
            ServerTextChannel channel = channelOpt.get();

            user.updateNickname(channel.getServer(), gameClient.getHabbo().getHabboInfo().getUsername(),
                    "Automatic Bot Verification");
            user.addRole(role, "Automatic Bot Verification");
            channel.sendMessage(
                    "Olá " + gameClient.getHabbo().getHabboInfo().getUsername() + "! Obrigado por se verificar.")
                    .exceptionally(e -> {
                        Main.LOGGER.error("unable to run VerificarCommand", e);
                        return null;
                    });

            gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verify.ok"),
                    RoomChatMessageBubbles.ALERT);
            return true;

        } else {
            gameClient.getHabbo().whisper(Main.getTexts().getValue("cmd.hotel.verify.errorparams"),
                    RoomChatMessageBubbles.ALERT);
            return true;
        }
    }
}
