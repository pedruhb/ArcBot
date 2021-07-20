package com.discord.botname.core.Command;

import com.discord.botname.commands.console.ReconnectApiCommand;
import com.discord.botname.commands.console.ReloadBotCommand;
import com.discord.botname.commands.console.ReloadPermissionsCommand;
import com.eu.habbo.core.consolecommands.ConsoleCommand;

public class CommandManagerConsole {

    public void Handle(){
        ConsoleCommand.addCommand(new ReconnectApiCommand("bot_reconnect", "reconnect the botname"));
        ConsoleCommand.addCommand(new ReloadBotCommand("bot_reload", "reload the botname"));
        ConsoleCommand.addCommand(new ReloadPermissionsCommand("bot_permissions_reload", "reload the permissions from ArcBot"));
    }
}
