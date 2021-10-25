package com.discord.arcbot.core.Command.CommandHandler;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import com.discord.arcbot.Main;

public class CommandTimeout {
    private Map<Integer, Timeout> users;
    public CommandTimeout() {
        this.users = new HashMap<Integer, Timeout>();
    }
    public void dispose() {
        this.users.clear();
    }
    public boolean CanTalk(long user) {
        for(Entry<Integer, Timeout> usr : this.users.entrySet()){
            Timeout u = usr.getValue();
            if(u.getId() == user){
                    if(Duration.between(u.getFinish(), Instant.now()).minusSeconds(Main.getConfig().getInt("commands.timeout", 5)).isNegative()){
                        
                        return false;
                    }else{
                        this.users.remove(usr.getKey());
                        return true;
                    }
            }
        }
    return true;
    }
    public void Add(long user){
        this.users.put(this.users.size() + 1, new Timeout(user, Instant.now()));
    }
}
