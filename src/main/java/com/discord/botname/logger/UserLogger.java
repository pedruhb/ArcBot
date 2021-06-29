package com.discord.botname.logger;

import com.discord.botname.Main;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemSoldEvent;
import com.eu.habbo.plugin.events.users.*;
import com.eu.habbo.plugin.events.users.catalog.UserCatalogItemPurchasedEvent;

import java.io.IOException;

public class UserLogger implements EventListener {

    @EventHandler
    public static void ChatLog(UserTalkEvent event) throws IOException {
        if(Main.getConfig().getValue("log_chat_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_chat_channel_id")).get().asServerTextChannel().get().
                    sendMessage("Usuário " + event.habbo.getHabboInfo().getUsername() + " disse: " + event.chatMessage.getMessage());
        }
    }

    @EventHandler
    public static void ConnectLog(UserLoginEvent event) {
        if(Main.getConfig().getValue("log_connect_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_connect_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acabou de entrar no hotel!");
        }
    }

    @EventHandler
    public static void DisconnectLog(UserDisconnectEvent event) {
        if(Main.getConfig().getValue("log_disconnect_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_disconnect_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acabou de sair do hotel!");
        }
    }

    @EventHandler
    public static void BuyRareLog(UserCatalogItemPurchasedEvent event) {
        if (Main.getConfig().getValue("log_buyrare_channel_id").length() > 15) {
            if (event.catalogItem.getBaseItems().size() == 1) {
                if (!event.catalogItem.isLimited())
                    return;
                HabboItem firstItem = (HabboItem) event.itemsList.toArray()[0];
                Main.getApi().getChannelById(Main.getConfig().getValue("log_buyrare_channel_id")).get().asServerTextChannel().get().
                        sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acaba de comprar o raro "+firstItem.getBaseItem().getFullName()+" lote "+firstItem.getLimitedSells()+" de "+event.catalogItem.getLimitedStack()+"!");
            }
        }
    }

    @EventHandler
    public static void CommandLogs(UserExecuteCommandEvent event) {
        if(Main.getConfig().getValue("log_commands_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_commands_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acabou de usar o comando "+event.command.getClass().getSimpleName());
        }
    }

    @EventHandler
    public static void MarketplaceLogs(MarketPlaceItemSoldEvent event) {
        if(Main.getConfig().getValue("log_marketplace_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_marketplace_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.purchaser.getHabboInfo().getUsername() + " acabou de comprar o item "+event.item.getBaseItem().getName()+" na feira livre.");
        }
    }

}