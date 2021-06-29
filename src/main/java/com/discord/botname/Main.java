package com.discord.botname;

import com.discord.botname.core.ConfigurationManager;
import com.discord.botname.core.Permission;
import com.discord.botname.core.PermissionsManager;
import com.discord.botname.core.TextsManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.discord.botname.utils.EmulatorLoad;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static ConfigurationManager config;
    private static TextsManager texts;
    private static PermissionsManager permission;

    public static final Logger LOGGER = LoggerFactory.getLogger(Main.class);
    @Override
    public boolean hasPermission(Habbo arg0, String arg1) {
        return false;
    }
    
    @Override
    public void onDisable() throws Exception {
    }

    @Override
    public void onEnable() throws Exception {
        Main.config = new ConfigurationManager();
        Main.texts = new TextsManager();
        Main.permission = new PermissionsManager();
        Emulator.getPluginManager().registerEvents(this, new EmulatorLoad());
    }

    public static ConfigurationManager getConfig() {
        return config;
    }

    public static TextsManager getTexts() {
        return texts;
    }

    public static PermissionsManager getPermissions() {
        return permission;
    }

}
