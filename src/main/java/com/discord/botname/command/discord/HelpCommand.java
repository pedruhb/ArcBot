package com.discord.botname.command.discord;

import com.discord.botname.Main;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import xyz.cf4jc.Arguments;
import xyz.cf4jc.Command;
import xyz.cf4jc.CommandHandler;

import java.awt.*;

public class HelpCommand extends Command {

    private final CommandHandler commandHandler;

    public HelpCommand(CommandHandler commandHandler) {
        super(Main.getTexts().getValue("cmd.help.key"), Main.getTexts().getValue("cmd.help.key"), Main.getTexts().getValue("cmd.help.desc"));
        this.commandHandler = commandHandler;
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args) {
    EmbedBuilder embed = new EmbedBuilder()
            .setTitle(Main.getTexts().getValue("help.title"))
            .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")));

        for (Command simpleCommand : commandHandler.getCommands()) {
            String usage = simpleCommand.identifier;
            if (usage.isEmpty()) {
                usage = simpleCommand.syntax;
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
