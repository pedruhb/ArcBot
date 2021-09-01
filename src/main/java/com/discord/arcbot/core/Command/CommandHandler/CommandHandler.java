

package com.discord.arcbot.core.Command.CommandHandler;

import com.discord.arcbot.Main;
import com.discord.arcbot.commands.discord.*;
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
        registerCommand(new AboutCommand(getValue("cmd.about.keys").split(";"), "", getValue("cmd.about.desc"), "cmd_about"));
        registerCommand(new DailyCommand(getValue("cmd.daily.keys").split(";"), "", getValue("cmd.daily.desc"), "cmd_daily"));
        registerCommand(new HallDiamondsCommand(getValue("cmd.habboprofile.keys").split(";"), "", getValue("cmd.habboprofile.desc"), "cmd_habboprofile"));
        registerCommand(new HallDiamondsCommand(getValue("cmd.halldiamonds.keys").split(";"), "", getValue("cmd.halldiamonds.desc"), "cmd_halldiamonds"));
        registerCommand(new HallEventosCommand(getValue("cmd.hallevents.keys").split(";"), "", getValue("cmd.hallevents.desc"), "cmd_hallevents"));
        registerCommand(new HallGotwCommand(getValue("cmd.hallgotw.keys").split(";"), "", getValue("cmd.hallgotw.desc"), "cmd_hallgotw"));
        registerCommand(new HelpCommand(getValue("cmd.help.keys").split(";"), "", getValue("cmd.help.desc"), "cmd_help", getCommands()));
        registerCommand(new PingPongCommand(getValue("cmd.ping.keys").split(";"), "", getValue("cmd.ping.desc"), "cmd_ping"));
        registerCommand(new RoomCommand(getValue("cmd.room.keys").split(";"), getValue("cmd.room.syntax"), getValue("cmd.room.desc"), "cmd_room"));
        registerCommand(new RoomsCommand(getValue("cmd.rooms.keys").split(";"), "", getValue("cmd.rooms.desc"), "cmd_rooms"));
        registerCommand(new ShipCommand(getValue("cmd.ship.keys").split(";"), getValue("cmd.ship.syntax"), getValue("cmd.ship.desc"), "cmd_ship"));
        registerCommand(new ShipUserCommand(getValue("cmd.shipuser.keys").split(";"), getValue("cmd.shipuser.syntax"), getValue("cmd.shipuser.desc"), "cmd_shipuser"));
        registerCommand(new UsersOnlineCommand(getValue("cmd.userson.keys").split(";"), "", getValue("cmd.userson.desc"), "cmd_userson"));
        registerCommand(new UserProfileCommand(getValue("cmd.userprofile.keys").split(";"), getValue("cmd.userprofile.syntax"), getValue("cmd.userprofile.desc"), "cmd_userprofile"));
        registerCommand(new VerificarCommand(getValue("cmd.verificar.keys").split(";"), getValue("cmd.verificar.syntax"), getValue("cmd.verificar.desc"), "cmd_verificar"));
        registerCommand(new ReloadPermissions(getValue("cmd.reloadpermissions.keys").split(";"), "", getValue("cmd.reloadpermissions.desc"), "cmd_reloadpermissions"));
        registerCommand(new ServerIconCommand(getValue("cmd.servericon.keys").split(";"), "", getValue("cmd.servericon.desc"), "cmd_servericon"));
        registerCommand(new AvatarCommand(getValue("cmd.avatar.keys").split(";"), getValue("cmd.avatar.syntax"), getValue("cmd.avatar.desc"), "cmd_avatar"));
        registerCommand(new KissCommand(getValue("cmd.kiss.keys").split(";"), getValue("cmd.kiss.syntax"), getValue("cmd.kiss.desc"), "cmd_kiss"));
        registerCommand(new HugCommand(getValue("cmd.hug.keys").split(";"), getValue("cmd.hug.syntax"), getValue("cmd.hug.desc"), "cmd_hug"));
        registerCommand(new SlapCommand(getValue("cmd.slap.keys").split(";"), getValue("cmd.slap.syntax"), getValue("cmd.slap.desc"), "cmd_slap"));
        registerCommand(new ReloadTextsCommand(getValue("cmd.reloadtexts.keys").split(";"), "", getValue("cmd.reloadtexts.desc"), "cmd_reloadtexts"));
        registerCommand(new NsfwCommand(getValue("cmd.nsfw.keys").split(";"), getValue("cmd.nsfw.syntax"), getValue("cmd.nsfw.desc"), "cmd_nsfw"));
        registerCommand(new ReloadActivityCommand(getValue("cmd.reloadactivity.keys").split(";"), "", getValue("cmd.reloadactivity.desc"), "cmd_reloadactivity"));
        registerCommand(new WhereIsCommand(getValue("cmd.whereis.keys").split(";"), "", getValue("cmd.whereis.desc"), "cmd_whereis"));
        registerCommand(new LimitedRaresCommand(getValue("cmd.limitedrares.keys").split(";"), "", getValue("cmd.limitedrares.desc"), "cmd_limitedrares"));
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
            if (messageContent.startsWith(this.prefix)) {
                final Arguments args = new Arguments(messageContent.substring(this.prefix.length()));
                
                if (args.size() >= 1) {
                    for (final Command command : this.commands) {
                        for (String s : command.keys) {
                            if (s.toLowerCase().equals(args.get(0))) {

                                /* if(!Main.getPermissions().checkPermission(user, command.permission) && !event.getMessageAuthor().isServerAdmin()){
                                    event.getMessage().reply(Main.getTexts().getValue("cmd.permission.error"));
                                    return;
                                } */

                                command.execute(event, user, server, channel, args);
                            }
                        }
                    }
                }
            }
        }
    }
}
