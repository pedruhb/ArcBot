package com.discord.botname.commands.discord;

import com.discord.botname.Main;
import com.discord.botname.core.Command.CommandHandler.Arguments;
import com.discord.botname.core.Command.CommandHandler.Command;
import com.discord.botname.utils.Functions;
import com.google.gson.JsonObject;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.awt.*;

public class KissCommand extends Command {

    public KissCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {

        if (args.size() >= 1 && event.getMessage().getMentionedUsers().size() >= 1) {

            JsonObject nekosJson = Functions.getJsonFromUrl("https://nekos.life/api/v2/img/kiss");

            if(nekosJson == null){
                event.getMessage().reply(Main.getTexts().getValue("cmd.kiss.apierror"));
                return;
            }

            String message = Main.getTexts().getValue("cmd.kiss.success").replace("%user1%", viewer.getName());
            event.getMessage().reply(new EmbedBuilder().setColor(Color.decode(Main.getConfig().getValue("embed_color_hex"))).setDescription(message.replace("%user2%", event.getMessage().getMentionedUsers().get(0).getName())).setImage(nekosJson.get("url").getAsString()));

            return;

        } else {
            event.getMessage().reply(Main.getTexts().getValue("cmd.kiss.error"));
            return;
        }

    }
}