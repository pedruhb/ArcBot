package com.discord.arcbot.core.Command.CommandHandler;

import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

public abstract class Command
{
    public final String[] keys;
    public final String syntax;
    public final String description;
    public final String permission;
    public final Boolean verified;
    public Command(final String[] keys, final String syntax, final String description, final String permission, final Boolean verified) {
        this.keys = keys;
        this.syntax = syntax;
        this.description = description;
        this.permission = permission;
        this.verified = verified;

    }
    public abstract void execute(final MessageCreateEvent p0, final User p1, final Server p2, final ServerTextChannel p3, final Arguments p4, final HabboInfo Habbo);
    
}
