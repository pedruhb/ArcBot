package com.discord.arcbot.core.WordFilter;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.discord.arcbot.core.UsersManager;
import com.eu.habbo.Emulator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WordFilter {
  
    private static final Logger LOGGER = LoggerFactory.getLogger(UsersManager.class);
    public List<Word> words; 
  
    public WordFilter() {
        try {
            this.words = new ArrayList<Word>();
            LOGGER.info("[ArcBot] Wordfilter loading...");
            this.reload();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void reload() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); Statement statement = connection.createStatement(); ResultSet set = statement.executeQuery("SELECT * FROM bot_wordfilter")) {
            while (set.next()) {
                final Word text = new Word(set);
                this.words.add(text);
                
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
        LOGGER.info("[ArcBot] Wordfilter loaded!");
    }
public List<Word> GetWords() {
    return this.words;
}

}