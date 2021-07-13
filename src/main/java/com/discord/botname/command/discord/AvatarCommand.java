package com.discord.botname.command.discord;

import com.discord.botname.Main;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;

public class AvatarCommand extends Command {

    public AvatarCommand() {
        super(Main.getTexts().getValue("cmd.avatar.keys").split(";"), Main.getTexts().getValue("cmd.avatar.key"), Main.getTexts().getValue("cmd.avatar.desc"));
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {
        if (args.size() >= 1) {
            if (event.getMessage().getMentionedUsers().size() >= 1) {
                channel.sendMessage(new EmbedBuilder().setImage(event.getMessage().getMentionedUsers().get(0).getAvatar()));
                return;
            }
            for (User user : server.getMembers()) {
                if (user.getName().equalsIgnoreCase(args.get(0))) {
                    channel.sendMessage(new EmbedBuilder().setImage(user.getAvatar()));
                    return;
                }
            }
        } else {
            channel.sendMessage(Main.getTexts().getValue("cmd.avatar.none"));
            return;
        }
    }
}