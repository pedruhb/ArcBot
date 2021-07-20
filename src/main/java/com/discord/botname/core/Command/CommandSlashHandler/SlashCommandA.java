package com.discord.botname.core.Command.CommandSlashHandler;

import org.javacord.api.event.interaction.SlashCommandCreateEvent;

public abstract class SlashCommandA
{

    public final String name;
    public final String description;
    
    public SlashCommandA(final String name, final String description) {
        this.name = name;
        this.description = description;
    }

    public abstract void execute(final SlashCommandCreateEvent p0);

}
