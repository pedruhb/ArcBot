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

        //// Generic
        Main.getTexts().register("generic.success", "Success!");

        //// Log's
        Main.getTexts().register("log_started_message", "The emulator was turned on at %DATE%.");
        Main.getTexts().register("log_stopped_message", "The emulator was turned off at %DATE%.");
        Main.getTexts().register("log_take_photo_description", "Que linda foto;Que fotogênico :o;Essa foto ficou maravilhosa!");

        /// Discord Commands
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
        Main.getTexts().register("cmd.verify.invalid", "Código de verificação inválido! entre no hotel e use o comando :verificar para obter o seu código.");
        Main.getTexts().register("cmd.verify.success", "Hi %USERNAME%, thanks for verifying your account.");

        /// Hotel Commands
        Main.getTexts().register("cmd.hotel.verify.erroruser", "Nenhum usuário encontrado!");
        Main.getTexts().register("cmd.hotel.verify.errorrole", "ID do cargo de verificado inválido! verifique as configurações do bot.");
        Main.getTexts().register("cmd.hotel.verify.errorchannel", "ID do canal de verificações inválido! verifique as configurações do bot.");
        Main.getTexts().register("cmd.hotel.verify.errorparams", "Use o comando com o seu discord, exemplo: :verificar PedroHB#9569");
        Main.getTexts().register("cmd.hotel.verify.ok", "Você foi verificado com sucesso!");
        Main.getTexts().register("cmd.hotel.verifycode.ok", "Use o comando abaixo no canal de verificação");

        /// Currencys
        Main.getTexts().register("currency.diamonds.name", "diamantes");
        Main.getTexts().register("currency.duckets.name", "duckets");
        Main.getTexts().register("currency.credits.name", "credits");
        Main.getTexts().register("currency.gotws.name", "estrelas");
        Main.getTexts().register("events.points.name", "pontos");

        /// Embeds title
        Main.getTexts().register("hall.gotw.title", "GOTW Points Hall");
        Main.getTexts().register("hall.diamonds.title", "Diamonds Hall");
        Main.getTexts().register("hall.events.title", "Events Hall");
        Main.getTexts().register("help.title", "Commands");

        /// Commands Keys
        Main.getTexts().register("cmd.verificar.key", "verificar");
        Main.getTexts().register("cmd.userson.key", "userson");
        Main.getTexts().register("cmd.userprofile.key", "userprofile");
        Main.getTexts().register("cmd.ping.key", "ping");
        Main.getTexts().register("cmd.help.key", "help");
        Main.getTexts().register("cmd.hallgotw.key", "hallgotw");
        Main.getTexts().register("cmd.halleventos.key", "halleventos");
        Main.getTexts().register("cmd.halldiamonds.key", "halldiamantes");
        Main.getTexts().register("cmd.about.key", "about");

        /// Commands Description
        Main.getTexts().register("cmd.verificar.desc", "Check your account.");
        Main.getTexts().register("cmd.userson.desc", "Get the amount of users online");
        Main.getTexts().register("cmd.userprofile.desc", "Get User Profile");
        Main.getTexts().register("cmd.ping.desc", "Ping? Pong!");
        Main.getTexts().register("cmd.help.desc", "See the list of bot commands");
        Main.getTexts().register("cmd.hallgotw.desc", "Get the ranking of users with the most gotw");
        Main.getTexts().register("cmd.halleventos.desc", "Get the ranking of users with more event points");
        Main.getTexts().register("cmd.halldiamonds.desc", "Get ranking of users with more diamonds");
        Main.getTexts().register("cmd.about.desc", "Get some hotel status");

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
        Main.getConfig().register("embed_color_hex", "#6cfd00");

        // Logs
        Main.getConfig().register("log_emulator_channel_id", "0");
        Main.getConfig().register("log_chat_channel_id", "0");
        Main.getConfig().register("log_connect_channel_id", "0");
        Main.getConfig().register("log_disconnect_channel_id", "0");
        Main.getConfig().register("log_buyrare_channel_id", "0");
        Main.getConfig().register("log_chat_channel_id", "0");
        Main.getConfig().register("log_commands_channel_id", "0");
        Main.getConfig().register("log_marketplace_buy_channel_id", "0");
        Main.getConfig().register("log_marketplace_sell_channel_id", "0");
        Main.getConfig().register("log_purchase_channel_id", "0");
        Main.getConfig().register("log_camera_channel_id", "0");
        Main.getConfig().register("log_camera_channel_id", "0");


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
