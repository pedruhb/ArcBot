package com.discord.arcbot.core.Register;

import com.discord.arcbot.Main;
import com.eu.habbo.plugin.EventListener;

import java.io.IOException;

public class Settings implements EventListener {

    public static void register() throws IOException {

        /// Register Configs

        Main.getConfig().register("debug.enabled", "0");
        Main.getConfig().register("commands.timeout", "5");
        Main.getConfig().register("token", "YOURDISCORDTOKENHERE");
        Main.getConfig().register("prefix", ";");
        Main.getConfig().register("verification_channel_id", "0");
        Main.getConfig().register("verification_role_id", "0");
        Main.getConfig().register("log_wordfilter_channel_id", "0");
        Main.getConfig().register("wordfilter.message.enabled", "1");
        Main.getConfig().register("server_id", "0");
        Main.getConfig().register("count_user_channel_id", "0");
        Main.getConfig().register("count_marketplace_channel_id", "0");
        Main.getConfig().register("hall_allowed_ranks", "1,2,3,4,5,6,7,8,9,10");
        Main.getConfig().register("hall_limit", "6");
        Main.getConfig().register("hall_gotw_id", "103");
        Main.getConfig().register("embed_color_hex", "#6cfd00");
        Main.getConfig().register("furni_icon_url", "https://hotelurl.com/swf/dcr/hof_furni/%ITEMNAME%_icon.png");
        Main.getConfig().register("cmd.daily.enabled", "1");
        Main.getConfig().register("cmd.daily.credits", "5");
        Main.getConfig().register("cmd.daily.diamonds", "0");
        Main.getConfig().register("cmd.daily.pixels", "0");
        Main.getConfig().register("cmd.daily.points", "0");
        Main.getConfig().register("cmd.daily.points_type", "0");
        Main.getConfig().register("avatarimage_url", "https://habbo.com.br/habbo-imaging/avatarimage");
        Main.getConfig().register("cmd.shipuser.userone.x", "120");
        Main.getConfig().register("cmd.shipuser.userone.y", "5");
        Main.getConfig().register("cmd.shipuser.usertwo.x", "200");
        Main.getConfig().register("cmd.shipuser.usertwo.y", "5");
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
        Main.getConfig().register("room_thumbnail_url", "https://hotelurl.com/thumbnails/%ROOMID%.png");
        Main.getConfig().register("hotel_room_url", "https://hotelurl.com/room/%ROOMID%");
        Main.getConfig().register("requests_useragent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/55.0.2883.75 Safari/537.36");
        Main.getConfig().register("badges_url", "https://images.habbo.com/c_images/album1584/%BADGE%.png");
        Main.getConfig().register("trace_log.enabled", "0");
        Main.getConfig().register("activity_minutes", "5");
        Main.getConfig().register("server_invite", "https://discord.com/");

    }
}
