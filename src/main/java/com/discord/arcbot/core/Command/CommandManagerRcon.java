package com.discord.arcbot.core.Command;

import com.discord.arcbot.commands.rcon.GiveRoleCommand;
import com.eu.habbo.Emulator;


public class CommandManagerRcon {

    public void Handle(){
        Emulator.getRconServer().addRCONMessage("give_role_bydiscord", GiveRoleCommand.class);
    }




}
