package com.discord.botname.command.console;

import com.discord.botname.Main;
import com.eu.habbo.core.consolecommands.ConsoleCommand;
import org.javacord.api.DiscordApiBuilder;

public class ReconnectApiCommand extends ConsoleCommand {
    public ReconnectApiCommand(String permission, String keys)
    {
        super(permission, keys);
    }

    @Override
    public void handle(String[] params) {
        Main.getApi().disconnect();
        Main.api = new DiscordApiBuilder().setToken(Main.getConfig().getValue("token")).login().join();
        
    }
}
