package com.discord.botname.core;

import com.discord.botname.Main;
import com.discord.botname.command.discord.AboutCommand;
import com.discord.botname.command.discord.HelpCommand;
import com.discord.botname.command.discord.PingPongCommand;
import com.discord.botname.command.discord.UserProfileCommand;
import com.discord.botname.command.discord.UsersOnlinesCommand;
import com.discord.botname.command.discord.VerificarCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.cf4jc.CommandHandler;


public class CommandManagerDiscord {

    private static final Logger LOGGER = LoggerFactory.getLogger(CommandManagerDiscord.class);

    public void Handle(){
        CommandHandler registry = new CommandHandler(Main.getApi(), Main.getConfig().getValue("prefix"));

        registry.registerCommand(new UsersOnlinesCommand());
        registry.registerCommand(new AboutCommand());
        registry.registerCommand(new PingPongCommand());
        registry.registerCommand(new VerificarCommand());
        registry.registerCommand(new UserProfileCommand());
        registry.registerCommand(new HelpCommand(registry));

        LOGGER.info("[ArcBOT] Loaded "+registry.getCommands().size()+" commands!");
    }
}