package com.discord.arcbot.core.Register;

import com.eu.habbo.Emulator;
import com.eu.habbo.plugin.EventListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Permissions implements EventListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(Permissions.class);

    public static void register() throws IOException {

        registerPermission("cmd_about", "1");
        registerPermission("cmd_daily", "1");
        registerPermission("cmd_halldiamonds", "1");
        registerPermission("cmd_hallevents", "1");
        registerPermission("cmd_hallgotw", "1");
        registerPermission("cmd_help", "1");
        registerPermission("cmd_room", "1");
        registerPermission("cmd_rooms", "1");
        registerPermission("cmd_ship", "1");
        registerPermission("cmd_shipuser", "1");
        registerPermission("cmd_userson", "1");
        registerPermission("cmd_shipuser", "1");
        registerPermission("cmd_userprofile", "1");
        registerPermission("cmd_verificar", "1");
        registerPermission("cmd_ping", "1");
        registerPermission("cmd_reloadpermissions", "0");
        registerPermission("cmd_servericon", "1");
        registerPermission("cmd_avatar", "1");
        registerPermission("cmd_kiss", "1");
        registerPermission("cmd_hug", "1");
        registerPermission("cmd_slap", "1");
        registerPermission("cmd_reloadtexts", "0");
        registerPermission("cmd_nsfw", "1");
        registerPermission("cmd_reloadactivity", "0");
        registerPermission("cmd_habboprofile", "1");
        registerPermission("cmd_limitedrares", "1");

    }

    private static void registerPermission(String name, String defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `bot_permissions` ADD  `" + name + "` ENUM('0','1') NOT NULL DEFAULT  '" + defaultValue + "'")) {
                statement.execute();
                LOGGER.info("[ARCBot] - Adicionando a permissao \"" + name + "\"!");
                return;

            } catch (SQLException e) {
            }
        } catch (SQLException throwables) {

        }
    }

}
