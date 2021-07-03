package com.discord.botname.core;

import com.eu.habbo.Emulator;
import gnu.trove.map.hash.TIntObjectHashMap;
import gnu.trove.map.hash.TLongObjectHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PermissionsManager {

    private final static String insertPermission = "ALTER TABLE bot_permissions ADD COLUMN IF NOT EXISTS :permission ENUM(:options) NOT NULL DEFAULT :defaultPermission;";
    private final static String deletePermission = "ALTER TABLE bot_permissions DROP COLUMN IF EXISTS :permission;";
    private static final Logger LOGGER = LoggerFactory.getLogger(PermissionsManager.class);

    public final TLongObjectHashMap<Rank> ranks;

    public PermissionsManager() {
        this.ranks = new TLongObjectHashMap<>();
        this.reload();
        LOGGER.info("Discord Permissions Manager -> Loaded!");
    }

    public void reload() {
        this.loadPermissions();
    }

    private void loadPermissions() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM bot_permissions ORDER BY id ASC")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    Rank rank = null;
                    if (!this.ranks.containsKey(set.getLong("id"))) {
                        rank = new Rank(set);
                        this.ranks.put(set.getLong("id"), rank);
                    } else {
                        rank = this.ranks.get(set.getLong("id"));
                        rank.load(set);
                    }
                    System.out.println("-----");
                    System.out.println(rank.permissions.toString());
                    System.out.println("-----");
                    System.out.println(rank.variables.toString());
                    System.out.println("-----");

                }
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
    }


    public boolean permissionExists(String permission){
        for(Rank r : this.ranks.valueCollection()){
            if (r.getPermissions().containsKey(permission)){
                return true;
            }
        }
        return false;
    }


    public boolean hasPermission(Long roleId, String permission) {
        return this.hasPermission(ranks.get(roleId), permission);
    }

    public Rank getRank(long rankId) {
        return this.ranks.get(rankId);
    }

    public boolean hasPermission(Rank rank, String permission) {
        return rank.hasPermission(permission);
    }


    public boolean registerPermission(String permission, String defaultPermission){
        if (permissionExists(permission)){
            return true;
        }

        try {
            String sql = insertPermission.replace(":permission", "`"+permission+"`").replace(":options", "'0', '1'").replace(":defaultPermission", "'"+defaultPermission+"'");
            PreparedStatement preparedStatement = Emulator.getDatabase().getDataSource().getConnection().prepareStatement(sql);
            return preparedStatement.execute();
        } catch (SQLException exception) {
            exception.printStackTrace();
        } finally {
            loadPermissions();
        }
        return false;
    }

    public boolean deletePermission(String permission){
        if (!permissionExists(permission)){
            return true;
        }

        try {
            String sql = deletePermission.replace(":permission", "`"+permission+"`");
            PreparedStatement preparedStatement = Emulator.getDatabase().getDataSource().getConnection().prepareStatement(sql);
            return preparedStatement.execute();
        } catch (SQLException exception) {
            exception.printStackTrace();
        } finally {
            loadPermissions();
        }
        return false;
    }

}
