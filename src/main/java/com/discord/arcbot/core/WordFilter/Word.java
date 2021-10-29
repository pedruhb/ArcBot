package com.discord.arcbot.core.WordFilter;

import java.sql.SQLException;
import java.sql.ResultSet;

public class Word
{
    private final int id;
    private final String word;
    private final boolean hide;
    private final boolean mute;
    
    public Word(final ResultSet set) throws SQLException {
        this.id = set.getInt("id");
        this.word = set.getString("word");
        this.hide = set.getBoolean("hide");
        this.mute = set.getBoolean("mute");
    }
    
    public int getId() {
        return this.id;
    }
    
    public String getWord() {
        return this.word;
    }
    
    public boolean getHide() {
        return this.hide;
    }
    
    public boolean getMute() {
        return this.mute;
    }
    
    
}
