package com.discord.arcbot.core.Command.CommandSlashHandler;

import com.discord.arcbot.Main;
import com.discord.arcbot.commands.slash.AboutSlashCommand;
import com.discord.arcbot.commands.slash.PingPongSlashCommand;
import com.discord.arcbot.commands.slash.ServerIconSlashCommand;
import com.discord.arcbot.commands.slash.UsersOnlineSlashCommand;
import org.javacord.api.interaction.SlashCommand;
import org.javacord.api.interaction.SlashCommandInteraction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

public class SlashCommandHandler
{
    private static final Logger LOGGER = LoggerFactory.getLogger(SlashCommandHandler.class);
    ArrayList<SlashCommandA> commands;
    
    public SlashCommandHandler() {
        long millis = System.currentTimeMillis();
        this.commands = new ArrayList<SlashCommandA>();
        this.loadCommands();
        LOGGER.info("[ArcBot] Slash Command Handler -> Loaded! (" + (System.currentTimeMillis() - millis) + " MS, " + this.commands.size() + " commands)");
    }
    
    public void registerCommand(final SlashCommandA command) {
        try {
            this.commands.add(command);
        
            SlashCommand.with(command.name, command.description).createForServer(Main.getServer()).join();
            LOGGER.debug("Added slash command: {}", command.name);
        } catch (Exception e) {
            LOGGER.debug("Caught exception", e);
            LOGGER.error("[ARCBOT] Slash Commands error!");
        }
    }
    
    public void loadCommands() {
        registerCommand(new PingPongSlashCommand("ping", "simple ping command"));
        registerCommand(new UsersOnlineSlashCommand("onlines", "show online users amount"));
        registerCommand(new AboutSlashCommand("about", "show emulator info"));
        registerCommand(new ServerIconSlashCommand("servericon", "get server icon"));
    }

    public ArrayList<SlashCommandA> getCommands() {
        return this.commands;
    }

    public void start(){
        Main.getApi().addSlashCommandCreateListener(event -> {
            SlashCommandInteraction slashCommandInteraction = event.getSlashCommandInteraction();
            for (final SlashCommandA command : this.commands) {
                if (command.name.equals(slashCommandInteraction.getCommandName())) {
                    command.execute(event);
                }
            }
        });
    }

}
