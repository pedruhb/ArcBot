package com.discord.botname.utils;

import com.eu.habbo.Emulator;
import com.discord.botname.Main;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;

import java.io.IOException;

public class Register implements EventListener {
    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws IOException {

        //// Register Texts
        
        Main.getTexts().register("started_message", "The emulator was turned on at %DATE%.");
        Main.getTexts().register("stopped_message", "The emulator was turned off at %DATE%.");
        
        Main.getTexts().register("cmd.userson.text", "The hotel currently has %ONLINES% users in %ROOMS% rooms.");
        Main.getTexts().register("cmd.userprofile.none", "You need mention someone.");
        Main.getTexts().register("cmd.userprofile.not_found", "User not found!");
        Main.getTexts().register("cmd.userprofile.title", "%USERNAME%'s profile");
        Main.getTexts().register("cmd.userprofile.motto", "Motto:");
        Main.getTexts().register("cmd.userprofile.credits", "Credits:");
        Main.getTexts().register("cmd.userprofile.duckets", "Duckets:");
        Main.getTexts().register("cmd.userprofile.diamonds", "Diamonds:");
        Main.getTexts().register("cmd.userprofile.online", "Is online:");
        Main.getTexts().register("cmd.userprofile.achievementscore", "Achievement Score:");
        Main.getTexts().register("cmd.userprofile.respects", "Respects:");
        Main.getTexts().register("cmd.userprofile.rank", "Rank:");
        Main.getTexts().register("cmd.userprofile.lastlogin", "Last Login:");
        Main.getTexts().register("cmd.userprofile.room", "Room:");
        Main.getTexts().register("cmd.hotel.verify.erroruser", "Nenhum usuário encontrado!");
        Main.getTexts().register("cmd.hotel.verify.errorrole", "ID do cargo de verificado inválido! verifique as configurações do bot.");
        Main.getTexts().register("cmd.hotel.verify.errorchannel", "ID do canal de verificações inválido! verifique as configurações do bot.");
        Main.getTexts().register("cmd.hotel.verify.errorparams", "Use o comando com o seu discord, exemplo: :verificar PedroHB#9569");
        Main.getTexts().register("cmd.hotel.verify.ok", "Você foi verificado com sucesso!");
        /// Register Configs
        Main.getConfig().register("debug.enabled", "0");
        Main.getConfig().register("token", "YOURDISCORDTOKENHERE");
        Main.getConfig().register("prefix", ";");
        Main.getConfig().register("verification_channel_id", "0");
        Main.getConfig().register("verification_role_id", "0");
        Main.getConfig().register("server_id", "0");
        Main.getConfig().register("usercount_channel_id", "0");
        Main.getConfig().register("hall_allowed_ranks", "1,2,3,4,5,6,7,8,9,10");
        Main.getConfig().register("hall_limit", "6");
        Main.getConfig().register("hall_gotw_id", "103");


        // Logs
        Main.getConfig().register("log_emulator_channel_id", "0");
        Main.getConfig().register("log_chat_channel_id", "0");
        Main.getConfig().register("log_connect_channel_id", "0");
        Main.getConfig().register("log_disconnect_channel_id", "0");
        Main.getConfig().register("log_buyrare_channel_id", "0");
        Main.getConfig().register("log_chat_channel_id", "0");
        Main.getConfig().register("log_commands_channel_id", "0");
        Main.getConfig().register("log_marketplace_channel_id", "0");

        /// Register Permissions
        Main.getPermissions().registerPermission("cmd_userson", "1");

        /* --- Hotel Commands -- */
        Emulator.getTexts().register("commands.keys.cmd_bot_reconnect", "bot_reconnect");
        Emulator.getTexts().register("commands.description.cmd_bot_reconnect", ":bot_reconnect");
        Emulator.getTexts().register("commands.keys.cmd_bot_reload", "bot_reload");
        Emulator.getTexts().register("commands.description.cmd_bot_reload", ":bot_reload");
        Emulator.getTexts().register("commands.keys.cmd_bot_verificar_codigo", "verificarcodigo");
        Emulator.getTexts().register("commands.description.cmd_bot_verificar_codigo", ":verificarcodigo");
        Emulator.getTexts().register("commands.keys.cmd_bot_verificar", "verificar");
        Emulator.getTexts().register("commands.description.cmd_bot_verificar", ":verificar");

        Main.LOGGER.info("[ArcBot] was successfully loaded!");
    }
}
