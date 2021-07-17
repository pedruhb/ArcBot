package com.discord.botname.core;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.user.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;

public class UsersManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(UsersManager.class);


    public UsersManager() {
        long millis = System.currentTimeMillis();


        LOGGER.info("[ArcBot] Users Manager -> Loaded! (" + (System.currentTimeMillis() - millis) + " MS)");
    }

    public static HabboInfo getOfflineHabboInfoByDiscord(long id) {
        HabboInfo info = null;
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE discord = ? LIMIT 1")) {
            statement.setLong(1, id);
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    info = new HabboInfo(set);
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
        return info;
    }

    public static HabboInfo getOfflineHabboInfoByDiscord(String id) {
        HabboInfo info = null;
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM users WHERE discord = ? LIMIT 1")) {
            statement.setString(1, id);
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    info = new HabboInfo(set);
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
        return info;
    }

    public static long getDiscordByHabboOffline(int id) {   
        Long info = null;
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT discord FROM users WHERE id = ? LIMIT 1")) {
            statement.setInt(1, id);
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    info = set.getLong("discord");
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }

        if(info == null) info = Long.parseLong("0");

        return info;
    }
    
    public static long getDiscordByHabbo(int id) {   
        if (Emulator.getGameEnvironment().getHabboManager().getHabbo(id).getHabboStats().cache.containsKey("DISCORD")){
            return (long) Emulator.getGameEnvironment().getHabboManager().getHabbo(id).getHabboStats().cache.get("DISCORD");
        }

        return 0;
    }

    public static Habbo getHabboByDiscord(String userid) {
        synchronized (Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos()) {
            for (Map.Entry<Integer, Habbo> map : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
                if (map.getValue().getHabboStats().cache.containsKey("DISCORD") && map.getValue().getHabboStats().cache.get("DISCORD").equals(userid));
                return map.getValue();
            }
        }

        return null;
    }

    public static Habbo getHabboByDiscord(Long userid) {
        synchronized (Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos()) {
            for (Map.Entry<Integer, Habbo> map : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().entrySet()) {
                if (map.getValue().getHabboStats().cache.containsKey("DISCORD") && map.getValue().getHabboStats().cache.get("DISCORD").equals(userid));
                return map.getValue();
            }
        }

        return null;
    }

    public static boolean SetUserDiscord(int userId, Long discord) {


        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("UPDATE users SET `discord` = ? WHERE id = ? LIMIT 1")) {
            statement.setLong(1, discord);
            statement.setInt(2, userId);
            statement.execute();
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
            return false;
        }

        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(userId);
        if (habbo != null) {
            habbo.getHabboStats().cache.put("DISCORD", discord);
            habbo = null;
        };

        return true;
    }

    public static boolean GiveRole(int userId, Long roleId) {

        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(userId);
        if (habbo != null) {
            if(!habbo.getHabboStats().cache.containsKey("DISCORD")){
                habbo.alert(Main.getTexts().getValue("user.not_verified"));
                return false;
            }

                    Optional<Role> roleOpt = Main.getApi().getRoleById(roleId);
                    if(roleOpt.isPresent()) {
                        Role role = roleOpt.get();
                        Optional<User> userOpt = role.getServer().getMemberById(habbo.getHabboStats().cache.get("DISCORD").toString());
                        if(userOpt.isPresent()) {
                            User user = userOpt.get();
                        user.addRole(role, "[ArcBot] Role by catalog");
                        return true;
                    }else{
                        habbo.alert(Main.getTexts().getValue("user.not_in_server"));
                        return false;
                    }
                
                } else {
                        Main.LOGGER.error("Invalid Role: "+roleId + " To user: "+ habbo.getHabboInfo().getUsername());
                        return false;
                    }
            
        };

        return false;
    }

    public synchronized void dispose() {
        LOGGER.info("[ArcBot] User Manager -> Disposed!");
    }
}
