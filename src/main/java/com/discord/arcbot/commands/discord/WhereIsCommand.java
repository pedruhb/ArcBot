package com.discord.arcbot.commands.discord;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogItem;
import com.eu.habbo.habbohotel.catalog.CatalogPage;
import com.eu.habbo.habbohotel.items.Item;

import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;

public class WhereIsCommand extends Command {

    public WhereIsCommand(String[] keys, String syntax, String desc, String permission) {
        super(keys, syntax, desc, permission);
    }

    @Override
    public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args) {

        if (args.size() > 1) {
          

            String message = event.getMessageContent().replaceFirst(Main.getConfig().getValue("prefix", ";")+args.get(0)+ " ", "").replace(" ", "_");
    final Item Search = Emulator.getGameEnvironment().getItemManager().getItem(message);
    if(Search == null){
         Main.LOGGER.info(message);
    event.getMessage().reply("Not Found1.").join();  
    return;
    }

    final CatalogItem catalogItem = Emulator.getGameEnvironment().getCatalogManager().getCatalogItem(Search.getId());
    if (catalogItem == null) {
        event.getMessage().reply("Not Found2.").join();  
        return;
    }
    final CatalogPage catalogPage = Emulator.getGameEnvironment().getCatalogManager().getCatalogPage(catalogItem.getPageId());
    if (catalogPage == null) {
        event.getMessage().reply("Not Found3.").join();  
        return;
    }
    CatalogPage Parent1 = Emulator.getGameEnvironment().getCatalogManager().getCatalogPage(catalogPage.getParentId());
    CatalogPage Parent2 = Emulator.getGameEnvironment().getCatalogManager().getCatalogPage(Parent1.getParentId());

    if(Parent1 == null || Parent2 == null ){
        event.getMessage().reply("Not Found4.").join();
        return;
    }
    
    String Page = Parent2.getCaption() + " -> " + Parent1.getCaption() + " -> " + catalogPage.getCaption();
    if (catalogPage.getRank() <= 5) {
        EmbedBuilder embed = new EmbedBuilder()
        .setTitle("Where is the furni?")
        .setDescription("A furni was found with this name:")
        .setThumbnail(Main.getConfig().getValue("furni_icon_url").replace("%ITEMNAME%", catalogItem.getName().replace("*", "_")))
        .addField("Path:", Page)
        .addField("Name:", catalogItem.getName())
        .addInlineField("Cost Credits:", catalogItem.getCredits() + "")
        .addInlineField("Cost Points", catalogItem.getPoints() + "");
    event.getMessage().reply(embed).join();    
    return;
    } 




        }

    }
}
