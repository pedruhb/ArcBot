package com.discord.arcbot.core.Command.CommandHandler;

import java.time.Instant;

public class Timeout
{
    private final long id;
    private final Instant finish;
    
    public Timeout(long id, Instant time) {
        this.id = id;
        this.finish = time;
    }
    
    public long getId() {
        return this.id;
    }
    
    public Instant getFinish() {
        return this.finish;
    }
    
}
