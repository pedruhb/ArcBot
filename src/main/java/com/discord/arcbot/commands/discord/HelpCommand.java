package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;

import com.eu.habbo.habbohotel.users.HabboInfo;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.Message;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

import java.awt.*;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class HelpCommand extends Command {

    private final ArrayList<Command> commandHandler;

    public HelpCommand(String[] keys, String syntax, String desc, String permission, ArrayList<Command> arrayList, boolean verify) {
        super(keys, syntax, desc, permission, verify);
        this.commandHandler = arrayList;
    }

    @Override
    public void execute(MessageCreateEvent event, User user, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
    EmbedBuilder embed = new EmbedBuilder()
            .setTitle(Main.getTexts().getValue("help.title"))
            .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")));

        for (Command simpleCommand : commandHandler) {
            if(Main.getPermissions().checkPermission(user, simpleCommand.permission) || event.getMessageAuthor().isServerAdmin()) embed.addField("**_" + Main.getConfig().getValue("prefix") + simpleCommand.keys[0] + " "+simpleCommand.syntax+"_**", simpleCommand.description);
        }

        CompletableFuture<Message> mensagem = event.getMessage().reply(Main.getTexts().getValue("help.sentdm"));

        user.openPrivateChannel().join().sendMessage(embed)
                .exceptionally(e ->{
                    try {
                        mensagem.get().edit(Main.getTexts().getValue("help.errordm"));
                    } catch (InterruptedException interruptedException ) {
                        interruptedException.printStackTrace();
                    } catch (ExecutionException executionException) {
                        executionException.printStackTrace();
                    }
                    return null;
                });

        return;

    }
}
