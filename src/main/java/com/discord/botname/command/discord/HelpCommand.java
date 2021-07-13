package com.discord.botname.command.discord;

import com.discord.botname.Main;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

import java.awt.*;
import java.util.ArrayList;

public class HelpCommand extends Command {

    private final ArrayList<Command> commandHandler;

    public HelpCommand(ArrayList<Command> arrayList) {
        super(Main.getTexts().getValue("cmd.help.keys").split(";"), Main.getTexts().getValue("cmd.help.key"), Main.getTexts().getValue("cmd.help.desc"));
        this.commandHandler = arrayList;
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {
    EmbedBuilder embed = new EmbedBuilder()
            .setTitle(Main.getTexts().getValue("help.title"))
            .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")));

        for (Command simpleCommand : commandHandler) {
            String usage = simpleCommand.syntax;
            if (usage.isEmpty()) {
                usage = "cmd."+simpleCommand.keys[1]+".syntax";
            }
            String description = simpleCommand.description;
            embed.addField("**_" + Main.getConfig().getValue("prefix") + usage + "_**", description);
        }
        channel.sendMessage(embed).exceptionally(e -> {
            Main.LOGGER.error("unable to run HelpCommand", e);
            return null;
          });;
    }
}
