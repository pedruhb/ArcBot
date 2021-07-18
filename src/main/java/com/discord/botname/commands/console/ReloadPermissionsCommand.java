package com.discord.botname.commands.console;

import com.discord.botname.Main;
import com.eu.habbo.core.consolecommands.ConsoleCommand;

public class ReloadPermissionsCommand extends ConsoleCommand {
    public ReloadPermissionsCommand(String key, String command)
    {
        super(key, command);
    }

    @Override
    public void handle(String[] params) {
        Main.getPermissions().reloadPermissions();
    }
}