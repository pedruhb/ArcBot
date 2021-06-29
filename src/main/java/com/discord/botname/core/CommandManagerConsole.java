package com.discord.botname.core;

import com.discord.botname.command.console.ReconnectApiCommand;
import com.discord.botname.command.console.ReloadBotCommand;
import com.eu.habbo.core.consolecommands.ConsoleCommand;



public class CommandManagerConsole {

    public void Handle(){
        ConsoleCommand.addCommand(new ReconnectApiCommand("bot_reconnect", "reconnect the botname"));
        ConsoleCommand.addCommand(new ReloadBotCommand("bot_reload", "reload the botname"));
           }

}
