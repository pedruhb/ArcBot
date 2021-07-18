package com.discord.botname.commands.discord;

import com.discord.botname.Main;
import com.discord.botname.core.CommandHandler.Arguments;
import com.discord.botname.core.CommandHandler.Command;
import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

public class AvatarCommand extends Command {

    public AvatarCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {

        if (args.size() >= 1) {
            if (event.getMessage().getMentionedUsers().size() >= 1) {
                event.getMessage().reply(new EmbedBuilder().setImage(event.getMessage().getMentionedUsers().get(0).getAvatar()));
                return;
            }
            for (User user : server.getMembers()) {
                if (user.getName().equalsIgnoreCase(args.get(0))) {
                    event.getMessage().reply(new EmbedBuilder().setImage(user.getAvatar()));
                    return;
                }
            }
        } else {
            event.getMessage().reply(Main.getTexts().getValue("cmd.avatar.none"));
            return;
        }
    }
}