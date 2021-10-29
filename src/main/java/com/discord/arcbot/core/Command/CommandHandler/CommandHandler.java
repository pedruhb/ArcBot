

package com.discord.arcbot.core.Command.CommandHandler;

import com.discord.arcbot.Main;
import com.discord.arcbot.commands.discord.*;
import com.discord.arcbot.core.UsersManager;
import com.discord.arcbot.core.WordFilter.Word;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.DiscordApi;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import org.javacord.api.listener.message.MessageCreateListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

public class CommandHandler implements MessageCreateListener
{
    private static final Logger LOGGER = LoggerFactory.getLogger(CommandHandler.class);
    private final String prefix;
    ArrayList<Command> commands;
    
    public CommandHandler(final DiscordApi api, final String prefix) {
        long millis = System.currentTimeMillis();
          this.commands = new ArrayList<Command>();
        api.addMessageCreateListener((MessageCreateListener)this);
        this.prefix = prefix;
        this.loadCommands();
        LOGGER.info("[ArcBot] Command Handler -> Loaded! (" + (System.currentTimeMillis() - millis) + " MS, " + this.commands.size() + " commands)");
    }
    
    public void registerCommand(final Command command) {
        try {
            this.commands.add(command);
            LOGGER.debug("Added command: {}", command.keys[0]);
        } catch (Exception e) {
            LOGGER.error("Caught exception", e);
        }
        
        
    }
    
    public void loadCommands() {
        registerCommand(new AboutCommand(getValue("cmd.about.keys").split(";"), "", getValue("cmd.about.desc"), "cmd_about", false));
        registerCommand(new DailyCommand(getValue("cmd.daily.keys").split(";"), "", getValue("cmd.daily.desc"), "cmd_daily", true));
        registerCommand(new HallDiamondsCommand(getValue("cmd.habboprofile.keys").split(";"), "", getValue("cmd.habboprofile.desc"), "cmd_habboprofile", false));
        registerCommand(new HallDiamondsCommand(getValue("cmd.halldiamonds.keys").split(";"), "", getValue("cmd.halldiamonds.desc"), "cmd_halldiamonds", false));
        registerCommand(new HallEventosCommand(getValue("cmd.hallevents.keys").split(";"), "", getValue("cmd.hallevents.desc"), "cmd_hallevents", false));
        registerCommand(new HallGotwCommand(getValue("cmd.hallgotw.keys").split(";"), "", getValue("cmd.hallgotw.desc"), "cmd_hallgotw", false));
        registerCommand(new HelpCommand(getValue("cmd.help.keys").split(";"), "", getValue("cmd.help.desc"), "cmd_help", getCommands(), false));
        registerCommand(new PingPongCommand(getValue("cmd.ping.keys").split(";"), "", getValue("cmd.ping.desc"), "cmd_ping", false));
        registerCommand(new RoomCommand(getValue("cmd.room.keys").split(";"), getValue("cmd.room.syntax"), getValue("cmd.room.desc"), "cmd_room", false));
        registerCommand(new RoomsCommand(getValue("cmd.rooms.keys").split(";"), "", getValue("cmd.rooms.desc"), "cmd_rooms", false));
        registerCommand(new ShipCommand(getValue("cmd.ship.keys").split(";"), getValue("cmd.ship.syntax"), getValue("cmd.ship.desc"), "cmd_ship", false));
        registerCommand(new ShipUserCommand(getValue("cmd.shipuser.keys").split(";"), getValue("cmd.shipuser.syntax"), getValue("cmd.shipuser.desc"), "cmd_shipuser", false));
        registerCommand(new UsersOnlineCommand(getValue("cmd.userson.keys").split(";"), "", getValue("cmd.userson.desc"), "cmd_userson", false));
        registerCommand(new UserProfileCommand(getValue("cmd.userprofile.keys").split(";"), getValue("cmd.userprofile.syntax"), getValue("cmd.userprofile.desc"), "cmd_userprofile", false));
        registerCommand(new VerificarCommand(getValue("cmd.verificar.keys").split(";"), getValue("cmd.verificar.syntax"), getValue("cmd.verificar.desc"), "cmd_verificar", false));
        registerCommand(new ReloadPermissions(getValue("cmd.reloadpermissions.keys").split(";"), "", getValue("cmd.reloadpermissions.desc"), "cmd_reloadpermissions", false));
        registerCommand(new ServerIconCommand(getValue("cmd.servericon.keys").split(";"), "", getValue("cmd.servericon.desc"), "cmd_servericon", false));
        registerCommand(new AvatarCommand(getValue("cmd.avatar.keys").split(";"), getValue("cmd.avatar.syntax"), getValue("cmd.avatar.desc"), "cmd_avatar", false));
        registerCommand(new KissCommand(getValue("cmd.kiss.keys").split(";"), getValue("cmd.kiss.syntax"), getValue("cmd.kiss.desc"), "cmd_kiss", false));
        registerCommand(new HugCommand(getValue("cmd.hug.keys").split(";"), getValue("cmd.hug.syntax"), getValue("cmd.hug.desc"), "cmd_hug", false));
        registerCommand(new SlapCommand(getValue("cmd.slap.keys").split(";"), getValue("cmd.slap.syntax"), getValue("cmd.slap.desc"), "cmd_slap", false));
        registerCommand(new ReloadTextsCommand(getValue("cmd.reloadtexts.keys").split(";"), "", getValue("cmd.reloadtexts.desc"), "cmd_reloadtexts", false));
        registerCommand(new NsfwCommand(getValue("cmd.nsfw.keys").split(";"), getValue("cmd.nsfw.syntax"), getValue("cmd.nsfw.desc"), "cmd_nsfw", false));
        registerCommand(new ReloadActivityCommand(getValue("cmd.reloadactivity.keys").split(";"), "", getValue("cmd.reloadactivity.desc"), "cmd_reloadactivity", false));
    }

    public String getValue(String value){ return Main.getTexts().getValue(value); }

    public ArrayList<Command> getCommands() {
        return this.commands;
    }
    
    public void onMessageCreate(final MessageCreateEvent event) {
        if (!event.getMessageAuthor().isRegularUser()) {
            return;
        }
        if (event.getMessageAuthor().asUser().isPresent() && event.getServer().isPresent() && event.getServerTextChannel().isPresent()) {
            final User user = event.getMessageAuthor().asUser().get();
            final Server server = event.getServer().get();
            final ServerTextChannel channel = event.getServerTextChannel().get();
            final String messageContent = event.getMessageContent();
        
        for (Word word : Main.getWordFilter().GetWords()) {
    if (messageContent.contains(word.getWord())) {

        if(word.getHide()){
        event.deleteMessage("[ArcBot] WordFilter");
        if(Main.getConfig().getBoolean("wordfilter.message.enabled", true))
        event.getChannel().sendMessage(Main.getTexts().getValue("wordfilter.message").replace("%user%", user.getMentionTag()));
        }
        if(word.getMute()){
            user.mute(server, "[ArcBot] WordFilter");
        }

        if (Main.getConfig().getValue("log_wordfilter_channel_id").length() > 15) {
            Main.sendChannelMessage(Main.getConfig().getValue("log_wordfilter_channel_id"), Main.getTexts().getValue("log_wordfilter_message").replace("%user%", user.getMentionTag() + " ("+ user.getDiscriminatedName() +")").replace("%word%", word.getWord()).replace("%message%", messageContent));
        }
        break;
    }

}
            if (messageContent.startsWith(this.prefix)) {
                final Arguments args = new Arguments(messageContent.substring(this.prefix.length()));
                
                if (args.size() >= 1) {
                    if(!Main.getTimeout().CanTalk(user.getId())){
                        event.getMessage().reply(Main.getTexts().getValue("cmd.timeout_message").replace("%time%", Main.getConfig().getValue("commands.timeout", "5")));
                        return;
                    }
                    
                    Habbo Habbo = UsersManager.getHabboByDiscord(user.getId());
                    HabboInfo habboinfo;
                    if(Habbo == null){
                        habboinfo = UsersManager.getOfflineHabboInfoByDiscord(user.getId());
                    }else{
                        habboinfo = Habbo.getHabboInfo();
                    }
                    
                    for (final Command command : this.commands) {
                        for (String s : command.keys) {
                            if (s.toLowerCase().equals(args.get(0))) {

                                if(!Main.getPermissions().checkPermission(user, command.permission) && !event.getMessageAuthor().isServerAdmin()){
                                    event.getMessage().reply(Main.getTexts().getValue("cmd.permission.error"));
                                    return;
                                }
                                if(command.verified) {
                                    if(habboinfo == null){
                                        event.getMessage().reply(Main.getTexts().getValue("cmd.verification.error"));
                                        return;
                                    }
                                   
                                    command.execute(event, user, server, channel, args, habboinfo);
                                }
                                else {
                                    command.execute(event, user, server, channel, args, null);
                                }
                                Main.getTimeout().Add(user.getId());
                            }
                        }
                    }
                }
            }
        }
    }
}
