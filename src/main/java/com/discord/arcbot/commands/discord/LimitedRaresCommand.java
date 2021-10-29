package com.discord.arcbot.commands.discord;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.time.Duration;

import com.discord.arcbot.Main;
import com.discord.arcbot.core.Command.CommandHandler.Arguments;
import com.discord.arcbot.core.Command.CommandHandler.Command;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogItem;
import com.eu.habbo.habbohotel.users.HabboInfo;


import org.javacord.api.entity.channel.ServerTextChannel;
import org.javacord.api.entity.message.Message;
import org.javacord.api.entity.message.MessageBuilder;
import org.javacord.api.entity.message.embed.EmbedBuilder;
import org.javacord.api.entity.server.Server;
import org.javacord.api.entity.user.User;
import org.javacord.api.event.message.MessageCreateEvent;
import org.javacord.api.interaction.callback.InteractionImmediateResponseBuilder;

import gnu.trove.map.TIntObjectMap;
import pw.mihou.velen.pagination.Paginate;
import pw.mihou.velen.pagination.entities.Paginator;
import pw.mihou.velen.pagination.events.PaginateButtonEvent;
public class LimitedRaresCommand extends Command {

    public LimitedRaresCommand(String[] keys, String syntax, String desc, String permission, boolean verify) {
      super(keys, syntax, desc, permission, verify);
  }

  @Override
  public void execute(MessageCreateEvent event, User viewer, Server server, ServerTextChannel channel, Arguments args, HabboInfo Habbo) {
    List<String> list = new LinkedList<String>(Arrays.asList());
      TIntObjectMap<CatalogItem> items = Emulator.getGameEnvironment().getCatalogManager().getCatalogPage(Main.getConfig().getInt("cmd.limitedrares.pageids")).getCatalogItems();
     
      for (int ltdlist : items.keys()){
          if(ltdlist == 0)
                continue;
                CatalogItem ltd = Emulator.getGameEnvironment().getCatalogManager().getCatalogItem(ltdlist);
            if (ltd == null)
            continue;
              list.add(ltd.getId() + "");
            
            };
        
        new Paginate<String>(list).paginateWithButtons("LimitedRaresCommand-" + event.getMessageId(), event, new PaginateButtonEvent<String> () {

          @Override
          public MessageBuilder onInit(MessageCreateEvent event, String currentItem, int arrow, Paginator<String> paginator) {
            return new MessageBuilder().setEmbed(paginateEmbed(currentItem, arrow, paginator.size()));
          }

          @Override
          public void onPaginate(InteractionImmediateResponseBuilder responder,
            MessageCreateEvent event, Message paginateMessage,
            String currentItem, int arrow, Paginator<String> paginator) {

            paginateMessage.edit(paginateEmbed(currentItem, arrow, paginator.size()));

            // This is a required line (especially if you are editing the message not through
            // the responder).
            responder.respond();

          }

          @Override
          public MessageBuilder onEmptyPaginator(MessageCreateEvent event) {

            return new MessageBuilder()
              .setContent("**ERR**:: There are no items found.");

          }

          @Override
          public void onSelect(InteractionImmediateResponseBuilder responder,
            MessageCreateEvent event, Message paginateMessage,
            String itemSelected, int arrow, Paginator<String> paginator) {

            paginateMessage.delete();

          }

          private EmbedBuilder paginateEmbed(String currentItem, int arrow, int maximum) {
            
            CatalogItem ltd = Emulator.getGameEnvironment().getCatalogManager().getCatalogItem(Integer.valueOf(currentItem));
            
            EmbedBuilder LTD = new EmbedBuilder()
            .setTitle("Limited Rare")
            .setDescription("A special rare in our catalog!")
            .addField("Name: ", ltd.getName())
            .setThumbnail("https://swf.spacehotel.me/dcr/hof_furni/icons/"+ ltd.getName().replace("*", "_") + "_icon.png");
            if(ltd.isLimited())
            LTD.addInlineField("Sells: ", ltd.getLimitedSells() + " of " + ltd.getLimitedStack());
            LTD.addInlineField("Amount: ", ltd.getAmount() + "");
            if(ltd.getCredits() > 0)
            LTD.addInlineField("Cost Credits:", ltd.getCredits() + "");
            if(ltd.getPointsType() == 0 && ltd.getPoints() > 0)
            LTD.addInlineField("Cost Duckets:", ltd.getPoints() + "");
            if(ltd.getPointsType() == 5 && ltd.getPoints() > 0)
            LTD.addInlineField("Cost Diamonds:", ltd.getPoints() + "");

            return LTD;
          }

        }, Duration.ofMinutes(5));
        return;

    }
}