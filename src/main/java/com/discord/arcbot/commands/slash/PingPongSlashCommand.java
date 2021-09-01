package com.discord.arcbot.commands.slash;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandSlashHandler.SlashCommandA;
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