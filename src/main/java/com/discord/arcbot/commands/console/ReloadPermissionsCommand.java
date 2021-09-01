package com.discord.arcbot.commands.console;

import com.discord.arcbot.Main;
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