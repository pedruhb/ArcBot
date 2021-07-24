package com.discord.arcbot.core.Command;

import com.discord.arcbot.commands.console.ReconnectApiCommand;
import com.discord.arcbot.commands.console.ReloadBotCommand;
import com.discord.arcbot.commands.console.ReloadPermissionsCommand;
import com.eu.habbo.core.consolecommands.ConsoleCommand;

public class CommandManagerConsole {

    public void Handle(){
        ConsoleCommand.addCommand(new ReconnectApiCommand("bot_reconnect", "reconnect the arcbot"));
        ConsoleCommand.addCommand(new ReloadBotCommand("bot_reload", "reload the arcbot"));
        ConsoleCommand.addCommand(new ReloadPermissionsCommand("bot_permissions_reload", "reload the permissions from ArcBot"));
    }
}
