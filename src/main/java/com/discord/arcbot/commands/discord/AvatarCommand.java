package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

public class AvatarCommand extends Command {

    public AvatarCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
        super(keys, syntax, desc, permission, verify);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {

        if (args.size() >= 1) {
            if (event.getMessage().getMentionedUsers().size() >= 1) {
                event.getMessage().reply(new EmbedBuilder().setImage(event.getMessage().getMentionedUsers().get(0).getAvatar()));
                return;
            }
        }

        event.getMessage().reply(Main.getTexts().getValue("cmd.avatar.none"));
        return;

    }
}