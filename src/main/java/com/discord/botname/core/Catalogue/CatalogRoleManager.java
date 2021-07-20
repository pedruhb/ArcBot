package com.discord.botname.core.Catalogue;

import com.discord.botname.Main;
import com.discord.botname.utils.Role;
import com.eu.habbo.Emulator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class CatalogRoleManager
{
    private Map<Integer, Role> roles;
    
    public CatalogRoleManager() {
        this.roles = new HashMap<Integer, Role>();
        this.reload();
    }
    
    public void reload() {
        this.dispose();
        try (final Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             final PreparedStatement statement = connection.prepareStatement("SELECT * FROM `bot_catalog_roles`");
             final ResultSet set = statement.executeQuery()) {
            while (set.next()) {
                final Role Role = new Role(set);
                this.roles.put(set.getInt("id"), Role);
            }
        }
        catch (SQLException e) {
            Main.LOGGER.error("SQL Exception: ", e);
        }
    }
    
    public void dispose() {
        this.roles.clear();
    }
    
    public boolean hasRole(final int Role) {
        return this.roles.containsKey(Role);
    }
    
    public Role getRole(final int Role) {
        return this.roles.get(Role);
    }
}
