// 
// Decompiled by Procyon v0.5.36
// 

package com.discord.botname.core.CommandHandler;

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
    
    public Command(final String[] keys, final String syntax, final String description, final String permission) {
        this.keys = keys;
        this.syntax = syntax;
        this.description = description;
        this.permission = permission;
    }
    
    public abstract void execute(final MessageCreateEvent p0, final User p1, final Server p2, final ServerTextChannel p3, final Arguments p4);
}
