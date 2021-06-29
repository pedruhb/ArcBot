package com.discord.botname.command.console;

import com.discord.botname.Main;
import com.eu.habbo.core.consolecommands.ConsoleCommand;


public class ReloadBotCommand extends ConsoleCommand {
    public ReloadBotCommand(String key, String command)
    {
        super(key, command);
    }

    @Override
    public void handle(String[] params) {
        Main.getConfig().reload();
        Main.getTexts().reload();
        Main.getPermissions().reload();
    }
}
 