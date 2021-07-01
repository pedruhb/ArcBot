package com.discord.botname.command.discord;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import xyz.cf4jc.Arguments;
import xyz.cf4jc.Command;

import java.util.Map;


public class VerificarCommand extends Command {

    public VerificarCommand() {
        super( Main.getTexts().getValue("cmd.verificar.key"), Main.getTexts().getValue("cmd.verificar.key"), Main.getTexts().getValue("cmd.verificar.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        if(!String.valueOf(channel.getId()).equals(Main.getConfig().getValue("verification_channel_id"))) return;

        if(args.isEmpty() || args.size() != 2){
            channel.sendMessage("Código de verificação inválido! entre no hotel e use o comando :verificar para obter o seu código.")
            .exceptionally(e -> {
                Main.LOGGER.error("unable to run VerificarCommand", e);
                return null;
              });
            return;
        }

        if(args.get(1) == null){
            channel.sendMessage("Código de verificação inválido! entre no hotel e use o comando :verificar para obter o seu código.")
            .exceptionally(e -> {
                Main.LOGGER.error("unable to run VerificarCommand", e);
                return null;
              });
            return;
        }

        String codigoSecreto = args.get(1);

        for (Map.Entry<Integer, Habbo> set : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
            Habbo habbo2 = set.getValue();

            if(!habbo2.getHabboStats().cache.containsKey("BOTVER")) continue;

            if(habbo2.getHabboStats().cache.get("BOTVER").equals(codigoSecreto)){

                Role role = Main.getApi().getRoleById(Main.getConfig().getValue("verification_role_id")).get();
                user.updateNickname(channel.getServer(), habbo2.getHabboInfo().getUsername(), "Automatic Bot Verification");
                user.addRole(role, "Automatic Bot Verification");

                channel.sendMessage("Olá "+habbo2.getHabboInfo().getUsername()+"! Obrigado por se verificar.")
                .exceptionally(e -> {
                    Main.LOGGER.error("unable to run VerificarCommand", e);
                    return null;
                  });

                habbo2.getHabboStats().cache.remove("BOTVER");

                return;
            }

        }

        channel.sendMessage("Código de verificação inválido! entre no hotel e use o comando :verificar para obter o seu código.")
        .exceptionally(e -> {
            Main.LOGGER.error("unable to run VerificarCommand", e);
            return null;
          });
        return;

    }

}
