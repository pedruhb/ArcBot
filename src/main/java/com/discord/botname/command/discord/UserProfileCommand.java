package com.discord.botname.command.discord;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;
import com.eu.habbo.habbohotel.users.HabboManager;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

public class UserProfileCommand extends Command {

    public UserProfileCommand() {
        super(Main.getTexts().getValue("cmd.userprofile.keys").split(";"), Main.getTexts().getValue("cmd.userprofile.syntax"), Main.getTexts().getValue("cmd.userprofile.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
     
        if (args.size() <= 1){
            channel.sendMessage(Main.getTexts().getValue("cmd.userprofile.none"));
             return;
        }

        final Habbo habbo1 = Emulator.getGameEnvironment().getHabboManager().getHabbo(args.get(1));
        HabboInfo habbo;

        if(habbo1 == null){
             habbo = HabboManager.getOfflineHabboInfo(args.get(1));
        }else{
            habbo = habbo1.getHabboInfo();
        }

        
if(habbo == null){
    channel.sendMessage(Main.getTexts().getValue("cmd.userprofile.not_found"));
    return;
}
        EmbedBuilder profile = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle(Main.getTexts().getValue("cmd.userprofile.title").replace("%USERNAME%", habbo.getUsername()))
                .addField(Main.getTexts().getValue("cmd.userprofile.motto"), habbo.getMotto(), false)
                .addField(Main.getTexts().getValue("cmd.userprofile.credits"), String.valueOf(habbo.getCredits()), true)
                .addField(Main.getTexts().getValue("cmd.userprofile.duckets"), String.valueOf(habbo.getPixels()), true)
                .addField(Main.getTexts().getValue("cmd.userprofile.diamonds"), String.valueOf(habbo.getCurrencyAmount(Emulator.getConfig().getInt("seasonal.primary.type"))), true)
                .addField(Main.getTexts().getValue("cmd.userprofile.online"), habbo.isOnline() ? Emulator.getTexts().getValue("generic.yes") : Emulator.getTexts().getValue("generic.no"), true)
                .addField(Main.getTexts().getValue("cmd.userprofile.achievementscore"), String.valueOf(habbo.getHabboStats().getAchievementScore()), true)
                .addField(Main.getTexts().getValue("cmd.userprofile.respects"), String.valueOf(habbo.getHabboStats().respectPointsReceived), true)
                .setTimestamp(Instant.now())
                .addField(Main.getTexts().getValue("cmd.userprofile.rank"), habbo.getRank().getName(), false);

        if (!habbo.isOnline()) {
             String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date(habbo.getLastOnline() * 1000L));
             profile.addField(Main.getTexts().getValue("cmd.userprofile.lastlogin"), date, false);
        } else if (habbo.getCurrentRoom() != null) {
             profile.addField(Main.getTexts().getValue("cmd.userprofile.room"), habbo.getCurrentRoom().getName(), false);
        }
        channel.sendMessage(profile).exceptionally(e -> {
            Main.LOGGER.error("unable to run UserProfileCommand", e);
            return null;
        });
    }
}