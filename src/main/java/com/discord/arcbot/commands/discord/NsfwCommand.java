package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;

import com.eu.habbo.habbohotel.users.HabboInfo;

import com.discord.arcbot.utils.Functions;
import com.google.gson.JsonObject;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.awt.*;
import java.util.Arrays;

public class NsfwCommand extends Command {

    public NsfwCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        if(!channel.isNsfw()){
            event.getMessage().reply(Main.getTexts().getValue("cmd.nsfw.error_channel"));
            return;
        }

        String[] nsfwAlloweds = {"solog", "feet", "lewdkemo", "solo", "cum", "les", "erokemo", "bj", "pwankg", "ero", "hololewd", "tits", "nsfw_neko_gif", "eroyuri", "holoero", "pussy", "Random_hentai_gif", "yuri", "keta", "neko", "hentai", "feetg", "eron", "erok", "cum_jpg", "nsfw_avatar", "erofeet", "blowjob", "spank", "kuni", "classic", "waifu", "femdom", "boobs", "trap", "lewd", "pussy_jpg", "anal", "futanari", "ngif", "lewdk"};

        EmbedBuilder embed = new EmbedBuilder()
                .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                .setTitle("Variáveis disponíveis");
        for(int count=0; count < nsfwAlloweds.length; count++) {
                 embed.addInlineField(nsfwAlloweds[count], Main.getConfig().getValue("prefix")+args.get(0)+" "+nsfwAlloweds[count]);
        }


        if (args.size() >= 2) {

            String aaa = args.get(1);

            switch(aaa){
                case "lesbian":
                    aaa = "les";
                    break;
                case "neko":
                    aaa = "nsfw_neko_gif";
                    break;
            }

            if(!Arrays.asList(nsfwAlloweds).contains(aaa)){
                event.getMessage().reply(embed);
                return;
            }

            JsonObject nekosJson = Functions.getJsonFromUrl("https://nekos.life/api/v2/img/"+aaa);
            if(nekosJson == null){
                event.getMessage().reply(Main.getTexts().getValue("cmd.nsfw.error_api"));
                return;
            }

            event.getMessage().reply(new EmbedBuilder().setColor(Color.decode(Main.getConfig().getValue("embed_color_hex"))).setImage(nekosJson.get("url").getAsString()));
            return;

        } else {
            event.getMessage().reply(embed);
            return;
        }

    }
}