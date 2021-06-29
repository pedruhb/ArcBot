package com.discord.botname.command.hotel;

import com.discord.botname.Main;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import org.javacord.api.entity.channel.Channel;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.user.User;
import org.javacord.api.util.logging.ExceptionLogger;
import org.javacord.core.entity.user.Member;

import java.util.Random;

import static com.discord.botname.Main.getApi;

public class VerificarCommand extends Command {

    public VerificarCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) {

        if (params.length >= 2) {

            String discord = params[1];

            User user = Main.getApi().getServerById(Main.getConfig().getValue("server_id")).get().getMemberByDiscriminatedName(discord).get();

            if(user == null){
                gameClient.getHabbo().whisper("Nenhum usuário encontrado!", RoomChatMessageBubbles.ALERT);
                return true;
            }

            ServerTextChannel channel = Main.getApi().getServerTextChannelById(Main.getConfig().getValue("verification_channel_id")).get();
            Role role = Main.getApi().getRoleById(Main.getConfig().getValue("verification_role_id")).get();

            if(role == null){
                gameClient.getHabbo().whisper("ID do cargo de verificado inválido! verifique as configurações do bot.");
                return true;
            }

            if(channel == null){
                gameClient.getHabbo().whisper("ID do canal de verificações inválido! verifique as configurações do bot.");
                return true;
            }

            user.updateNickname(channel.getServer(), gameClient.getHabbo().getHabboInfo().getUsername(), "Automatic Bot Verification");
            user.addRole(role, "Automatic Bot Verification");

            channel.sendMessage("Olá "+gameClient.getHabbo().getHabboInfo().getUsername()+"! Obrigado por se verificar.")
                    .exceptionally(ExceptionLogger.get());

            gameClient.getHabbo().whisper("Você foi verificado com sucesso!", RoomChatMessageBubbles.ALERT);
            return true;

        } else {
            gameClient.getHabbo().whisper("Use o comando com o seu discord, exemplo: :verificar PedroHB#9569", RoomChatMessageBubbles.ALERT);
            return true;
        }
    }
}
