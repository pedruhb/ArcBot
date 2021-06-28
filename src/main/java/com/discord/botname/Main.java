package com.discord.botname;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.discord.botname.utils.EmulatorLoad;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;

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
        Emulator.getPluginManager().registerEvents(this, new EmulatorLoad());

    }

}
