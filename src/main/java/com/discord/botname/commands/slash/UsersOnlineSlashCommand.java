package com.discord.botname.commands.slash;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandSlashHandler.SlashCommandA;
import com.eu.habbo.Emulator;
import org.javacord.api.entity.message.MessageFlag;
import org.javacord.api.event.interaction.SlashCommandCreateEvent;

public class UsersOnlineSlashCommand extends SlashCommandA {

    public UsersOnlineSlashCommand(String name, String desc) {
        super(name, desc);
    }

    @Override
    public void execute(SlashCommandCreateEvent event) {

        event.getSlashCommandInteraction().createImmediateResponder()
                .setContent(Main.getTexts().getValue("cmd.userson.text").replace("%ONLINES%", Integer.toString(Emulator.getGameEnvironment().getHabboManager().getOnlineCount())).replace("%ROOMS%", Integer.toString(Emulator.getGameEnvironment().getRoomManager().getActiveRooms().size())))
                .setFlags(MessageFlag.EPHEMERAL)
                .respond();

    }
}