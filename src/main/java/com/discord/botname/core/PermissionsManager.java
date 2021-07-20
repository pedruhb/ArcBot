package com.discord.botname.core;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import org.javacord.api.entity.permission.Role;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;

import java.sql.*;
import java.util.*;

public class PermissionsManager {

    private static PermissionsManager instance;
    private static final Object monitor = new Object();
    private final Map<String, Object> cache = Collections.synchronizedMap(new HashMap<String, Object>());


    public Boolean hasPermission(Long roleId, String permission) {
        if(cache.get(roleId+"-"+permission) == null) return false;
       return cache.get(roleId+"-"+permission).toString().equals("1");
    }

    public void reloadPermissions() {
        cache.clear();
        loadPermissions();
        Main.LOGGER.info("[ArcBot] Permissions Reloaded!");

    }

    public static PermissionsManager cache() {
        if (instance == null) {
            synchronized (monitor) {
                if (instance == null) {
                    instance = new PermissionsManager();
                }
            }
        }
        return instance;
    }

    public void loadPermissions() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM bot_permissions ORDER BY id ASC")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    PermissionsManager.cache().load(set);
                }
            }
        } catch (SQLException e) {
            Main.LOGGER.error("Caught SQL exception", e);
        }
    }

    private void load(ResultSet set) throws SQLException {
        ResultSetMetaData meta = set.getMetaData();
        for (int i = 1; i < meta.getColumnCount() + 1; i++) {
            cache.put(set.getLong("id")+"-"+meta.getColumnName(i), set.getString(i));
        }
    }

    public boolean checkPermission(User user, String permission) {

        Optional<Server> serverOpt = Main.getApi().getServerById(Main.getConfig().getValue("server_id"));
        if (!serverOpt.isPresent()) return false;
        Server server = serverOpt.get();
        List<Role> role = user.getRoles(server);

        for (int i = 0; i<user.getRoles(server).size(); i++) {
            if(this.hasPermission(role.get(i).getId(), permission)) return true;
        }

        return false;

        /*
        for (int i = 0; i<user.getRoles(server).size(); i++) {
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT "+permission+" FROM bot_permissions WHERE id = ?")) {
                statement.setLong(1, role.get(i).getId());
                try (ResultSet set = statement.executeQuery()) {
                    if (set.next()) {
                        if (set.getInt(permission) == 1) return true;
                    }
                }
            } catch (SQLException e) {
                LOGGER.error("Caught SQL exception", e);
                return false;
            }
        }
        return false;

         */
    }


}