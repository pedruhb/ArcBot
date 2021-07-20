package com.discord.botname.commands.slash;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandSlashHandler.SlashCommandA;
import org.javacord.api.entity.message.MessageFlag;
import org.javacord.api.event.interaction.SlashCommandCreateEvent;

public class PingPongSlashCommand extends SlashCommandA {

    public PingPongSlashCommand(String name, String desc) {
        super(name, desc);
    }

    @Override
    public void execute(SlashCommandCreateEvent event) {

        event.getSlashCommandInteraction().createImmediateResponder()
                .setContent(Main.getTexts().getValue("cmd.pingpong.text"))
                .setFlags(MessageFlag.EPHEMERAL)
                .respond();

    }
}