package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.util.Map;
import java.util.Optional;


public class VerificarCommand extends Command {

    public VerificarCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        if(!String.valueOf(channel.getId()).equals(Main.getConfig().getValue("verification_channel_id"))) return;

        if(args.isEmpty() || args.size() != 2){
            event.getMessage().reply(Main.getTexts().getValue("cmd.verify.invalid"))
            .exceptionally(e -> {
                Main.LOGGER.error("unable to run VerificarCommand", e);
                return null;
              });
            return;
        }

        if(args.get(1) == null){
            event.getMessage().reply(Main.getTexts().getValue("cmd.verify.invalid"))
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
                    viewer.updateNickname(channel.getServer(), habbo2.getHabboInfo().getUsername(), "Automatic Bot Verification");
                    viewer.addRole(role, "Automatic Bot Verification");

                    event.getMessage().reply(Main.getTexts().getValue("cmd.verify.success").replace("%USERNAME%", habbo2.getHabboInfo().getUsername()))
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

        event.getMessage().reply(Main.getTexts().getValue("cmd.verify.invalid"))
        .exceptionally(e -> {
            Main.LOGGER.error("Unable to run VerificarCommand", e);
            return null;
          });
        return;

    }

}
