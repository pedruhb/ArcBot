package com.discord.arcbot.core;

import com.discord.arcbot.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogManager;

import org.javacord.api.entity.activity.ActivityType;

import java.sql.*;
import java.util.*;

public class ActivityManager {

    private static ActivityManager instance;
    private static final Object monitor = new Object();
    private final Map<Integer, String> type = Collections.synchronizedMap(new HashMap<Integer, String>());
    private final Map<Integer, String> text = Collections.synchronizedMap(new HashMap<Integer, String>());

    public void load() {
        type.clear();
        text.clear();

        Integer i = 0;
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                PreparedStatement statement = connection.prepareStatement("SELECT * FROM bot_activity")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    type.put(i, set.getString("type"));
                    text.put(i, set.getString("text"));
                    i++;
                }
            }
        } catch (SQLException e) {
            Main.LOGGER.error("Caught SQL exception", e);
        }

        Main.LOGGER.info("[ArcBot] Activity Manager Loaded!");
    }

    public static ActivityManager instance() {
        if (instance == null) {
            synchronized (monitor) {
                if (instance == null) {
                    instance = new ActivityManager();
                }
            }
        }
        return instance;
    }

    public void startTask() {

        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                try {
                    if (text.size() <= 1)
                        return;

                    int randomIndex = (int) (Math.random() * text.size());

                    ActivityType typeAct = ActivityType.PLAYING;
                    switch (type.get(randomIndex)) {
                        case "streaming":
                            typeAct = ActivityType.STREAMING;
                            break;
                        case "listening":
                            typeAct = ActivityType.LISTENING;
                            break;
                        case "watching":
                            typeAct = ActivityType.WATCHING;
                            break;
                        case "competing":
                            typeAct = ActivityType.COMPETING;
                            break;
                    }

                    if (Emulator.getGameEnvironment() != null) {
                        Main.getApi().updateActivity(typeAct, text.get(randomIndex).toString()
                                .replace("%online%",
                                        Emulator.getGameEnvironment().getHabboManager().getOnlineCount() + "")
                                .replace("%paginas%",
                                        Emulator.getGameEnvironment().getCatalogManager().catalogPages.size() + "")
                                .replace("%items%", CatalogManager.catalogItemAmount + "")
                                .replace("%roomsloaded%",
                                        Emulator.getGameEnvironment().getRoomManager().loadedRoomsCount() + ""));
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        Timer t = new Timer();
        t.schedule(task, 1, (60 * (1000 * (Main.getConfig().getInt("activity_minutes")))));
    }

}