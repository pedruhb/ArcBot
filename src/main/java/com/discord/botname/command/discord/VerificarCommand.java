package com.discord.botname.command.discord;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

import java.util.Map;
import java.util.Optional;


public class VerificarCommand extends Command {

    public VerificarCommand() {
        super(Main.getTexts().getValue("cmd.verificar.keys").split(";"), Main.getTexts().getValue("cmd.verificar.syntax"), Main.getTexts().getValue("cmd.verificar.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {

        if(!String.valueOf(channel.getId()).equals(Main.getConfig().getValue("verification_channel_id"))) return;

        if(args.isEmpty() || args.size() != 2){
            channel.sendMessage(Main.getTexts().getValue("cmd.verify.invalid"))
            .exceptionally(e -> {
                Main.LOGGER.error("unable to run VerificarCommand", e);
                return null;
              });
            return;
        }

        if(args.get(1) == null){
            channel.sendMessage(Main.getTexts().getValue("cmd.verify.invalid"))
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

                Optional<Role> roleOpt = Main.getApi().getRoleById(Main.getConfig().getValue("verification_role_id"));
                if(roleOpt.isPresent()) {
                    Role role = roleOpt.get();
                    user.updateNickname(channel.getServer(), habbo2.getHabboInfo().getUsername(), "Automatic Bot Verification");
                    user.addRole(role, "Automatic Bot Verification");

                    channel.sendMessage(Main.getTexts().getValue("cmd.verify.success").replace("%USERNAME%", habbo2.getHabboInfo().getUsername()))
                            .exceptionally(e -> {
                                Main.LOGGER.error("Unable to run VerificarCommand", e);
                                return null;
                            });

                    habbo2.getHabboStats().cache.remove("BOTVER");
                } else {
                    Main.LOGGER.error("Invalid Role.");
                }
                return;
            }

        }

        channel.sendMessage(Main.getTexts().getValue("cmd.verify.invalid"))
        .exceptionally(e -> {
            Main.LOGGER.error("Unable to run VerificarCommand", e);
            return null;
          });
        return;

    }

}
