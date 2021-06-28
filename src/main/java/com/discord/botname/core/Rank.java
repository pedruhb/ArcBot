package com.discord.botname.core;

import com.eu.habbo.habbohotel.permissions.PermissionSetting;
import gnu.trove.map.hash.THashMap;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class Rank {

    private final int id;

    private final THashMap<String, Permission> permissions;
    private final THashMap<String, String> variables;

    public Rank(ResultSet set) throws SQLException {
        this.permissions = new THashMap<>();
        this.variables = new THashMap<>();
        this.id = set.getInt("id");
        this.load(set);
    }

    public void load(ResultSet set) throws SQLException {
        ResultSetMetaData meta = set.getMetaData();
        for (int i = 1; i < meta.getColumnCount() + 1; i++) {
            this.variables.put(meta.getColumnName(i), set.getString(i));
        }
    }

    public boolean hasPermission(String key) {
        if (this.permissions.containsKey(key)) {
            Permission permission = this.permissions.get(key);
            return permission.setting == PermissionSetting.ALLOWED ;
        }
        return false;
    }

    public int getId() {
        return this.id;
    }

    public THashMap<String, Permission> getPermissions() {
        return this.permissions;
    }

    public THashMap<String, String> getVariables() {
        return this.variables;
    }


}

