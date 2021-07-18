package com.discord.botname.commands.console;

import com.discord.botname.Main;
import com.eu.habbo.core.consolecommands.ConsoleCommand;
import org.javacord.api.DiscordApiBuilder;

public class ReconnectApiCommand extends ConsoleCommand {

    public ReconnectApiCommand(String key, String command)
    {
        super(key, command);
    }

    @Override
    public void handle(String[] params) {
        Main.getApi().disconnect();
        Main.api = new DiscordApiBuilder()
                .setToken(Main.getConfig().getValue("token"))
                .setAllIntents()
                .login()
                .join();
    }
}