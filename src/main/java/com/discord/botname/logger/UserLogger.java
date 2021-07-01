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
    public static void PurchaseLog(UserCatalogFurnitureBoughtEvent event) {
        if(Main.getConfig().getValue("log_purchase_channel_id").length() > 15) {
            CatalogPage page = Emulator.getGameEnvironment().getCatalogManager().getCatalogPage(event.catalogItem.getPageId());
            Main.getApi().getChannelById(Main.getConfig().getValue("log_purchase_channel_id")).get().asServerTextChannel().get().
                    sendMessage("O Usuário " + event.habbo.getHabboInfo().getUsername() + " acabou de comprar "+event.catalogItem.getAmount()+"x "+event.catalogItem.getName()+" na página "+page.getCaption()+" do catálogo!");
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
                    .setTitle(event.habbo.getHabboInfo().getUsername() + " comprou uma nova foto!")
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
                    .setTitle(event.habbo.getHabboInfo().getUsername()+" publicou um item na feira livre!")
                    .setDescription("")
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .setThumbnail("https://hubbiz.biz/swf/dcr/hof_furni/"+event.item.getBaseItem().getName()+"_icon.png")
                    .addField("Item", event.item.getBaseItem().getFullName())
                    .addField("Valor", event.price + " diamantes")
                    .addField("Lote", event.item.getLimitedSells()+" de "+event.item.getLimitedStack());

            Main.getApi().getChannelById(Main.getConfig().getValue("log_marketplace_sell_channel_id")).get().asServerTextChannel().get().
                    sendMessage(embed);
        }
    }

    @EventHandler
    public static void MarketPlaceItemSoldLog(MarketPlaceItemSoldEvent event) {
        if(Main.getConfig().getValue("log_marketplace_buy_channel_id").length() > 15) {
            EmbedBuilder embed = new EmbedBuilder()
                    .setTitle(event.purchaser.getHabboInfo().getUsername()+" comprou um item na feira livre!")
                    .setDescription("")
                    .setColor(Color.decode(Main.getConfig().getValue("embed_color_hex")))
                    .setThumbnail("https://hubbiz.biz/swf/dcr/hof_furni/"+event.item.getBaseItem().getName()+"_icon.png")
                    .addField("Item", event.item.getBaseItem().getFullName())
                    .addField("Valor", event.price + " diamantes")
                    .addField("Lote", event.item.getLimitedSells()+" de "+event.item.getLimitedStack())
                    .addField("Vendedor", event.seller.getHabboInfo().getUsername());

            Main.getApi().getChannelById(Main.getConfig().getValue("log_marketplace_buy_channel_id")).get().asServerTextChannel().get().
                    sendMessage(embed);
        }
    }




}