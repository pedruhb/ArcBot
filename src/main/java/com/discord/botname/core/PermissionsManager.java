package com.discord.botname.core;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.HabboPlugin;
import gnu.trove.map.hash.THashMap;
import gnu.trove.map.hash.TIntIntHashMap;
import gnu.trove.map.hash.TIntObjectHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

public class PermissionsManager {

    private final static String insertPermission = "ALTER TABLE bot_permissions ADD COLUMN IF NOT EXISTS :permission ENUM(:options) NOT NULL DEFAULT :defaultPermission;";
    private final static String deletePermission = "ALTER TABLE bot_permissions DROP COLUMN IF EXISTS :permission;";
    private static final Logger LOGGER = LoggerFactory.getLogger(PermissionsManager.class);

    private final TIntObjectHashMap<Rank> ranks;

    public PermissionsManager() {
        this.ranks = new TIntObjectHashMap<>();
        this.reload();
        LOGGER.info("Discord Permissions Manager -> Loaded!");
    }

    public void reload() {
        this.loadPermissions();
    }

    private void loadPermissions() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM permissions ORDER BY id ASC")) {
            try (ResultSet set = statement.executeQuery()) {
                while (set.next()) {
                    Rank rank = null;
                    if (!this.ranks.containsKey(set.getInt("id"))) {
                        rank = new Rank(set);
                        this.ranks.put(set.getInt("id"), rank);
                    } else {
                        rank = this.ranks.get(set.getInt("id"));
                        rank.load(set);
                    }
                }
            }
        } catch (SQLException e) {
            LOGGER.error("Caught SQL exception", e);
        }
    }

    public boolean rankExists(int rankId) {
        return this.ranks.containsKey(rankId);
    }


    public Rank getRank(int rankId) {
        return this.ranks.get(rankId);
    }

    public Collection<Rank> getRanks(){
        return this.ranks.valueCollection();
    }

    public boolean hasPermission(String permission) {
        return this.hasPermission(permission);
    }

    public boolean hasPermission(String role, String permission) {
        if (this.hasPermission(role, permission))
            return true;
        return false;
    }

    public boolean hasPermission(Rank rank, String permission) {
        return rank.hasPermission(permission);
    }

    public List<Rank> getAllRanks() {
        return new ArrayList<>(this.ranks.valueCollection());
    }

    public boolean permissionExists(String permission){
        for(Rank r : this.ranks.valueCollection()){
            if (r.getPermissions().containsKey(permission)){
                return true;
            }
        }
        return false;
    }

    public boolean registerPermission(String permission, String defaultPermission, String... options){
        if (permissionExists(permission)){
            return true;
        }

        try {
            StringBuilder stringBuilder = new StringBuilder();
            for(String s : options){
                if (stringBuilder.toString().equals("")){
                    stringBuilder.append("'").append(s).append("'");
                } else {
                    stringBuilder.append(", '").append(s).append("'");
                }
            }

            String sql = insertPermission.replace(":permission", "`"+permission+"`").replace(":options", stringBuilder.toString()).replace(":defaultPermission", "'"+defaultPermission+"'");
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
