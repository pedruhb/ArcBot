

package com.discord.botname.core.CommandHandler;

import com.discord.botname.command.discord.*;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import org.javacord.api.DiscordApi;
import java.util.ArrayList;
import org.javacord.api.listener.message.MessageCreateListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
        this.reloadCommands();
        LOGGER.info("[ArcBot] Command Handler -> Loaded! (" + (System.currentTimeMillis() - millis) + " MS, " + this.commands.size() + "commands)");
    }
    
    public void registerCommand(final Command command) {
        try {
            this.commands.add(command);
            LOGGER.debug("Added command: {}", command.keys[1]);
        } catch (Exception e) {
            LOGGER.error("Caught exception", e);
        }
        
        
    }
    
    public void reloadCommands() {
        registerCommand(new AboutCommand());
        registerCommand(new DailyCommand());
        registerCommand(new HallDiamondsCommand());
        registerCommand(new HallEventosCommand());
        registerCommand(new HallGotwCommand());
        registerCommand(new HelpCommand(getCommands()));
        registerCommand(new PingPongCommand());
        registerCommand(new RoomCommand());
        registerCommand(new RoomsCommand());
        registerCommand(new ShipCommand());
        registerCommand(new ShipUserCommand());
        registerCommand(new UsersOnlinesCommand());
        registerCommand(new UserProfileCommand());
        registerCommand(new VerificarCommand());
        
        
    }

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
                                command.execute(event, user, server, channel, args);
                            }
                        }
                    }
                }
            }
        }
    }
}
