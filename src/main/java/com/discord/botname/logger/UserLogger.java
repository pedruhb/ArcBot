package com.discord.botname.logger;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.catalog.CatalogPage;
import com.eu.habbo.habbohotel.users.HabboItem;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemOfferedEvent;
import com.eu.habbo.plugin.events.marketplace.MarketPlaceItemSoldEvent;
import com.eu.habbo.plugin.events.users.*;
import com.eu.habbo.plugin.events.users.catalog.UserCatalogFurnitureBoughtEvent;
import com.eu.habbo.plugin.events.users.catalog.UserCatalogItemPurchasedEvent;
import org.javacord.api.entity.message.embed.EmbedBuilder;

import java.awt.*;
import java.io.IOException;

public class UserLogger implements EventListener {

    @EventHandler
    public static void ChatLog(UserTalkEvent event) throws IOException {
        if (Main.getConfig().getValue("log_chat_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_chat_channel_id")).get().asServerTextChannel().get().
                    sendMessage("Usuário " + event.habbo.getHabboInfo().getUsername() + " disse: " + event.chatMessage.getMessage());
        }
    }

    @EventHandler
    public static void ConnectLog(UserLoginEvent event) {
        if (Main.getConfig().getValue("log_connect_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_connect_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acabou de entrar no hotel!");
        }
    }

    @EventHandler
    public static void DisconnectLog(UserDisconnectEvent event) {
        if (Main.getConfig().getValue("log_disconnect_channel_id").length() > 15) {
            Main.getApi().getChannelById(Main.getConfig().getValue("log_disconnect_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acabou de sair do hotel!");
        }
    }

    @EventHandler
    public static void BuyItemLog(UserCatalogItemPurchasedEvent event) {
        if (event.catalogItem.getBaseItems().size() == 1) {

            HabboItem firstItem = (HabboItem) event.itemsList.toArray()[0];

            EmbedBuilder embed = new EmbedBuilder()
                    .setTitle(Main.getTexts().getValue("log_catalog_buy.title").replace("%USERNAME%", event.habbo.getHabboInfo().getUsername()))
                    .setDescription("")
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .setThumbnail(Main.getConfig().getValue("furni_icon_url").replace("%ITEMNAME%", firstItem.getBaseItem().getName().replace("*", "_")))
                    .addField(Main.getTexts().getValue("log_catalog_buy.item"), firstItem.getBaseItem().getName())
                    .addField(Main.getTexts().getValue("log_catalog_buy.amount"), "" + event.itemsList.size());

            if(firstItem.isLimited())
                embed.addField(Main.getTexts().getValue("log_catalog_buy.ltd"), Main.getTexts().getValue("log_catalog_buy.ltd.value").replace("%SELLS%", "" + event.catalogItem.getLimitedSells()).replace("%STACK%", "" + event.catalogItem.getLimitedStack()));


            if (Main.getConfig().getValue("log_purchase_channel_id").length() > 15 && !firstItem.isLimited()) {
                Main.getApi().getChannelById(Main.getConfig().getValue("log_purchase_channel_id")).get().asServerTextChannel().get().
                        sendMessage(embed);
            } else if (Main.getConfig().getValue("log_buyrare_channel_id").length() > 15 && firstItem.isLimited()) {
                Main.getApi().getChannelById(Main.getConfig().getValue("log_buyrare_channel_id")).get().asServerTextChannel().get().
                        sendMessage(embed);
            }

        }
    }

    @EventHandler
    public static void CommandLogs(UserExecuteCommandEvent event) {
        if(Main.getConfig().getValue("log_commands_channel_id").length() > 15) {

            String message = "";
            for (String s : event.params) {
                message += s + " ";
            }

            EmbedBuilder embed = new EmbedBuilder()
                    .setTitle(Main.getTexts().getValue("log_commands.title").replace("%USERNAME%", event.habbo.getHabboInfo().getUsername()))
                    .setDescription("")
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .addInlineField(Main.getTexts().getValue("log_commands.command"), event.command.getClass().getSimpleName())
                    .addInlineField(Main.getTexts().getValue("log_commands.success"), ""+event.isSuccess())
                    .addField(Main.getTexts().getValue("log_commands.params"), message);

            Main.getApi().getChannelById(Main.getConfig().getValue("log_purchase_channel_id")).get().asServerTextChannel().get().
                    sendMessage(embed);

        }
    }

    @EventHandler
    public static void OnUserTakePhotoEvent(UserPurchasePictureEvent event) {
        if(Main.getConfig().getValue("log_camera_channel_id").length() > 15) {
            if (event.habbo.getHabboStats().cache.containsKey("LastPhotoLog")) {
                Integer lastlog = Integer.getInteger(event.habbo.getHabboStats().cache.get("LastPhotoLog").toString());
                if (lastlog + 10 > Emulator.getIntUnixTimestamp())
                    return;
            }

            String[] texto = Main.getTexts().getValue("log_take_photo_description").split(";");

            EmbedBuilder embed = new EmbedBuilder()
                    .setTitle(Main.getTexts().getValue("log_take_photo_title").replace("%USERNAME%", event.habbo.getHabboInfo().getUsername()))
                    .setDescription(texto[(int) (Math.random() * texto.length)])
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .setThumbnail(event.url);

            Main.getApi().getChannelById(Main.getConfig().getValue("log_camera_channel_id")).get().asServerTextChannel().get().
                    sendMessage(embed);

            event.habbo.getHabboStats().cache.put("LastPhotoLog", Emulator.getIntUnixTimestamp());
        }
    }

    @EventHandler
    public static void MarketPlaceItemOfferedLog(MarketPlaceItemOfferedEvent event) {
        if(Main.getConfig().getValue("log_marketplace_sell_channel_id").length() > 15) {
            EmbedBuilder embed = new EmbedBuilder()
                    .setTitle(Main.getTexts().getValue("log_marketplace.sell.title").replace("%USERNAME%", event.habbo.getHabboInfo().getUsername()))
                    .setDescription("")
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .setThumbnail(Main.getConfig().getValue("furni_icon_url").replace("%ITEMNAME%", event.item.getBaseItem().getName().replace("*", "_")))
                    .addField(Main.getTexts().getValue("log_marketplace.item"), event.item.getBaseItem().getFullName())
                    .addField(Main.getTexts().getValue("log_marketplace.price"), event.price + " "+Main.getTexts().getValue("log_marketplace.currency"))
                    .addField(Main.getTexts().getValue("log_marketplace.ltd"), Main.getTexts().getValue("log_marketplace.ltd.value").replace("%SELLS%", ""+event.item.getLimitedSells()).replace("%STACK%", ""+event.item.getLimitedStack()));
            Main.getApi().getChannelById(Main.getConfig().getValue("log_marketplace_sell_channel_id")).get().asServerTextChannel().get().
                    sendMessage(embed);
        }
    }

    @EventHandler
    public static void MarketPlaceItemSoldLog(MarketPlaceItemSoldEvent event) {
        if(Main.getConfig().getValue("log_marketplace_buy_channel_id").length() > 15) {
            EmbedBuilder embed = new EmbedBuilder()
                    .setTitle(Main.getTexts().getValue("log_marketplace.buy.title").replace("%USERNAME%", event.purchaser.getHabboInfo().getUsername()))
                    .setDescription("")
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .setThumbnail(Main.getConfig().getValue("furni_icon_url").replace("%ITEMNAME%", event.item.getBaseItem().getName().replace("*", "_")))
                    .addField(Main.getTexts().getValue("log_marketplace.item"), event.item.getBaseItem().getFullName())
                    .addField(Main.getTexts().getValue("log_marketplace.price"), event.price + " "+Main.getTexts().getValue("log_marketplace.currency"))
                    .addField(Main.getTexts().getValue("log_marketplace.ltd"), Main.getTexts().getValue("log_marketplace.ltd.value").replace("%SELLS%", ""+event.item.getLimitedSells()).replace("%STACK%", ""+event.item.getLimitedStack()))
                    .addField(Main.getTexts().getValue("log_marketplace.seller"), event.seller.getHabboInfo().getUsername());

            Main.getApi().getChannelById(Main.getConfig().getValue("log_marketplace_buy_channel_id")).get().asServerTextChannel().get().
                    sendMessage(embed);
        }
    }

}