package com.discord.arcbot.core.Command;

import com.discord.arcbot.commands.hotel.DiscordCommand;
import com.discord.arcbot.commands.hotel.ReconnectApiCommand;
import com.discord.arcbot.commands.hotel.ReloadBotCommand;
import com.discord.arcbot.commands.hotel.VerificarCodigoCommand;
import com.discord.arcbot.commands.hotel.VerificarCommand;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class CommandManagerHotel {

    private static final Logger LOGGER = LoggerFactory.getLogger(CommandManagerHotel.class);

    public static void Handle(){
        CommandHandler.addCommand(new ReconnectApiCommand("cmd_bot_reconnect", Emulator.getTexts().getValue("commands.keys.cmd_bot_reconnect").split(";")));
        CommandHandler.addCommand(new ReloadBotCommand("cmd_bot_reload", Emulator.getTexts().getValue("commands.keys.cmd_bot_reload").split(";")));
        CommandHandler.addCommand(new VerificarCodigoCommand("cmd_bot_verificar_codigo", Emulator.getTexts().getValue("commands.keys.cmd_bot_verificar_codigo").split(";")));
        CommandHandler.addCommand(new VerificarCommand("cmd_bot_verificar", Emulator.getTexts().getValue("commands.keys.cmd_bot_verificar").split(";")));
        CommandHandler.addCommand(new DiscordCommand("cmd_discord", Emulator.getTexts().getValue("commands.keys.cmd_discord").split(";")));
    }

    public static void checkDatabase() {
        boolean reloadPermissions = false;

        reloadPermissions = registerPermission("cmd_bot_reconnect", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_bot_reload", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_bot_verificar_codigo", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_bot_verificar", "'0', '1', '2'", "1", reloadPermissions);

        if (reloadPermissions) Emulator.getGameEnvironment().getPermissionsManager().reload();

    }

    private static boolean registerPermission(String name, String options, String defaultValue, boolean defaultReturn)
    {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection())
        {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `permissions` ADD  `" + name +"` ENUM(  " + options + " ) NOT NULL DEFAULT  '" + defaultValue + "'"))
            {
                statement.execute();
                LOGGER.info("[ARCBot] - Adicionando a permissao \"" + name +"\"!");
                return true;
            }
        }
        catch (SQLException e) {}
        return defaultReturn;
    }

}
