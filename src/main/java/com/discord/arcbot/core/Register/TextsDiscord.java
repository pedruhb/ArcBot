package com.discord.arcbot.core.Register;

import com.discord.arcbot.Main;
import com.eu.habbo.plugin.EventListener;

import java.io.IOException;

public class TextsDiscord implements EventListener {

    public static void register() throws IOException {

        //// Generic
        Main.getTexts().register("generic.success", "Success!");
        Main.getTexts().register("cmd.permission.error", "You don't have permission to use this command!");
        Main.getTexts().register("cmd.verification.error", "You must verify your account to use this command!");
        Main.getTexts().register("cmd.timeout_message", "You can only send commands every %time% seconds!");
        /// WordFilter
        Main.getTexts().register("wordfilter.message", "%user% You can't say it here!");
        /// Channel Counter
        Main.getTexts().register("usercount_text", "Online users: %COUNT%");
        Main.getTexts().register("marketplacecount_text", "Avaiable Items: %COUNT%");

        //// Log's
        Main.getTexts().register("log_wordfilter_message", "The user: %user% told a banned word: `%word%`, the message was: `%message%`");
        Main.getTexts().register("log_started_message", "The emulator was turned on at %DATE%.");
        Main.getTexts().register("log_stopped_message", "The emulator was turned off at %DATE%.");
        Main.getTexts().register("log_take_photo_title", "%USERNAME% bought a new photo!");
        Main.getTexts().register("log_take_photo_description", "Que linda foto!;Que fotogênico :o;Essa foto ficou maravilhosa!;UAU!;Deve ter usado photoshop para ficar tão top assim!;Uma bela paisagem...");
        Main.getTexts().register("log_marketplace.sell.title", "%USERNAME% published an item at the marketplace!");
        Main.getTexts().register("log_marketplace.buy.title", "%USERNAME% bought an item at the marketplace!");
        Main.getTexts().register("log_marketplace.item", "Item");
        Main.getTexts().register("log_marketplace.price", "Amount");
        Main.getTexts().register("log_marketplace.ltd", "Lote");
        Main.getTexts().register("log_marketplace.ltd.value", "%SELLS% de %STACK%");
        Main.getTexts().register("log_marketplace.seller", "Seller");
        Main.getTexts().register("log_marketplace.currency", "diamonds");
        Main.getTexts().register("log_catalog_buy.title", "%USERNAME% bought by the store");
        Main.getTexts().register("log_catalog_buy.item", "Item");
        Main.getTexts().register("log_catalog_buy.amount", "Amount");
        Main.getTexts().register("log_catalog_buy.ltd", "Lote");
        Main.getTexts().register("log_catalog_buy.ltd.value", "%SELLS% de %STACK%");
        Main.getTexts().register("log_commands.title", "%USERNAME% used a command!");
        Main.getTexts().register("log_commands.command", "Command");
        Main.getTexts().register("log_commands.params", "Params");
        Main.getTexts().register("log_commands.success", "Success?");

        /// UsersOnlinesCommand
        Main.getTexts().register("cmd.userson.text", "The hotel currently has %ONLINES% users in %ROOMS% rooms.");

        /// UserProfileCommand
        Main.getTexts().register("cmd.userprofile.none", "You need mention someone.");
        Main.getTexts().register("cmd.userprofile.not_found", "User not found!");
        Main.getTexts().register("cmd.userprofile.title", "%USERNAME%'s profile");
        Main.getTexts().register("cmd.userprofile.motto", "Motto:");
        Main.getTexts().register("cmd.userprofile.credits", "Credits:");
        Main.getTexts().register("cmd.userprofile.duckets", "Duckets:");
        Main.getTexts().register("cmd.userprofile.diamonds", "Diamonds:");
        Main.getTexts().register("cmd.userprofile.online", "Is online:");
        Main.getTexts().register("cmd.userprofile.achievementscore", "Achievement Score:");
        Main.getTexts().register("cmd.userprofile.respects", "Respects:");
        Main.getTexts().register("cmd.userprofile.rank", "Rank:");
        Main.getTexts().register("cmd.userprofile.lastlogin", "Last Login:");
        Main.getTexts().register("cmd.userprofile.room", "Room:");
        Main.getTexts().register("cmd.verify.invalid", "Invalid verification code! enter the hotel and use the command :verify to get your code.");
        Main.getTexts().register("cmd.verify.success", "Hi %USERNAME%, thanks for verifying your account.");

        // HabboProfileCommand
        
        Main.getTexts().register("cmd.userprofile.success", "Here is it:");
        
        /// AboutCommand
        Main.getTexts().register("cmd.about.statistics", "Hotel Statistics");
        Main.getTexts().register("cmd.about.onlines", "Online Users");
        Main.getTexts().register("cmd.about.rooms", "Active Rooms");
        Main.getTexts().register("cmd.about.shop", "Shop");
        Main.getTexts().register("cmd.about.shop.text", "%paginas% pages and %items% items.");
        Main.getTexts().register("cmd.about.ram", "RAM Usage");
        Main.getTexts().register("cmd.about.cpu", "CPU Cores");
        Main.getTexts().register("cmd.about.totalmemory", "Total Memory");
        Main.getTexts().register("cmd.about.uptime", "Uptime");

        /// DailyCommand
        Main.getTexts().register("cmd.daily_oops", "Oops! try again:");
        Main.getTexts().register("cmd.daily.success", "You have successfully redeemed your daily reward, come back in 24h.");
        Main.getTexts().register("cmd.daily.countdown", "You need to wait %HOURS% hours and %MINUTS% minuts to redeem your daily reward again.");

        /// Currencys
        Main.getTexts().register("currency.diamonds.name", "diamonds");
        Main.getTexts().register("currency.duckets.name", "duckets");
        Main.getTexts().register("currency.credits.name", "credits");
        Main.getTexts().register("currency.gotws.name", "stars");
        Main.getTexts().register("events.points.name", "points");

        /// Hall Commands
        Main.getTexts().register("hall.gotw.title", "GOTW Points Hall");
        Main.getTexts().register("hall.diamonds.title", "Diamonds Hall");
        Main.getTexts().register("hall.events.title", "Events Hall");

        /// HelpCommand
        Main.getTexts().register("help.title", "Commands");
        Main.getTexts().register("help.sentdm", "Enviei uma mensagem na sua DM ;)");
        Main.getTexts().register("help.errordm", "Não consegui enviar a mensagem em sua DM, verifique as suas permissões!");

        /// ReloadTextsCommand
        Main.getTexts().register("cmd.reloadtexts.text", "Texts reloaded!");

        /// WhereIsCommand

        /// ShipUserCommand
        Main.getTexts().register("cmd.shipuser.argserror", "You need to mention two users!");
        Main.getTexts().register("cmd.shipuser.1user.error", "I didn't find the first user!");
        Main.getTexts().register("cmd.shipuser.2user.error", "I didn't find the second user!");
        Main.getTexts().register("cmd.shipuser.percent", "%USERONE% and %USERTWO% are %LOVE% compatible!");
        Main.getTexts().register("cmd.shipuser.message.1", "Esse casal jamais daria certo;Hora de passar pra frente!");
        Main.getTexts().register("cmd.shipuser.message.2", "Pode até dar certo.;Vai precisar insistir um pouco...");
        Main.getTexts().register("cmd.shipuser.message.3", "Opa, ou eles já se conhecem, ou o destino sorriu pra eles!");
        Main.getTexts().register("cmd.shipuser.message.4", "Já são um casal perfeito!;Meu casal <3");
        Main.getTexts().register("cmd.shipuser.message", "Here it is: ");

        /// SadButTrueCommand
        Main.getTexts().register("cmd.sadbuttrue.message.error", "Where's the meme message?");
        Main.getTexts().register("cmd.sadbuttrue.success", "Here is your meme");
        Main.getTexts().register("cmd.sadbuttrue.naodefinido", "Undefined");

        /// RoomsCommand
        Main.getTexts().register("cmd.rooms.title", "Top 10 Rooms with the most users");
        Main.getTexts().register("cmd.rooms.none", "There is none room loaded.");
        
        /// RoomCommand
        Main.getTexts().register("cmd.room.title", "Room Info");
        Main.getTexts().register("cmd.room.nome", "Name:");
        Main.getTexts().register("cmd.room.desc", "Description");
        Main.getTexts().register("cmd.room.usuarios", "Users Now:");
        Main.getTexts().register("cmd.room.dono", "Owner:");
        Main.getTexts().register("cmd.room.error", "I didn't find any room with this name.");
        

        /// ShipCommand
        Main.getTexts().register("cmd.ship.error", "Você precisa mencionar dois usuários!");
        Main.getTexts().register("cmd.ship.lovelevel", ":heartpulse: ***Nível de love entre ");
        Main.getTexts().register("cmd.ship.e", "e");
        Main.getTexts().register("cmd.ship.lovelevel.fim", ":***");
        Main.getTexts().register("cmd.ship.nomecasal", "Nome de casal:");
        Main.getTexts().register("cmd.ship.message.1", "Esse casal jamais daria certo;Hora de passar pra frente!");
        Main.getTexts().register("cmd.ship.message.2", "Pode até dar certo.;Vai precisar insistir um pouco...");
        Main.getTexts().register("cmd.ship.message.3", "Opa, ou eles já se conhecem, ou o destino sorriu pra eles!");
        Main.getTexts().register("cmd.ship.message.4", "Já são um casal perfeito!;Meu casal <3");

        /// PingPongCommand
        Main.getTexts().register("cmd.pingpong.text", "Pong!");
        Main.getTexts().register("cmd.reloadpermissions.text", "Success!");

        /// ServerIconCommand
        Main.getTexts().register("cmd.servericon.error", "Não consegui obter o ícone desse servidor :(\"");

        /// KissCommand
        Main.getTexts().register("cmd.kiss.success", "**%user1%** deu um beijo em **%user2%**.");
        Main.getTexts().register("cmd.kiss.apierror", "Erro ao obter imagem de API.");
        Main.getTexts().register("cmd.kiss.error", "Você deve mencionar uma pessoa.");

        /// HugCommand
        Main.getTexts().register("cmd.hug.success", "**%user1%** abraçou **%user2%**.");
        Main.getTexts().register("cmd.hug.apierror", "Erro ao obter imagem de API.");
        Main.getTexts().register("cmd.hug.error", "Você deve mencionar uma pessoa.");

        /// SlapCommand
        Main.getTexts().register("cmd.slap.success", "**%user1%** bateu no **%user2%**.");
        Main.getTexts().register("cmd.slap.apierror", "Erro ao obter imagem de API.");
        Main.getTexts().register("cmd.slap.error", "Você deve mencionar uma pessoa.");

        /// NSFWCommand
        Main.getTexts().register("cmd.nsfw.error_channel", "Eu não posso enviar contéudo NSFW neste canal!");
        Main.getTexts().register("cmd.nsfw.error", "Erro de variável :c");
        Main.getTexts().register("cmd.nsfw.error_api", "Erro com a API de imagens :c");

        /// ReloadActivityCommand
        Main.getTexts().register("cmd.reloadactivity.error", "Sucesso!");


        /// Commands Keys
        Main.getTexts().register("cmd.verificar.keys", "verificar;verify");
        Main.getTexts().register("cmd.userson.keys", "userson;usersonlines;usuarios;onlines;users");
        Main.getTexts().register("cmd.userprofile.keys", "userprofile;profile;perfil");
        Main.getTexts().register("cmd.ping.keys", "ping;pingpong");
        Main.getTexts().register("cmd.help.keys", "help;ajuda;commands");
        Main.getTexts().register("cmd.hallgotw.keys", "hallgotw;hallg");
        Main.getTexts().register("cmd.hallevents.keys", "halleventos;hallev;hallevents");
        Main.getTexts().register("cmd.halldiamonds.keys", "halldiamantes;halldiamonds.halldimas");
        Main.getTexts().register("cmd.about.keys", "about;sobre;info;uptime");
        Main.getTexts().register("cmd.avatar.keys", "avatar");
        Main.getTexts().register("cmd.ship.keys", "ship;shipar;casal");
        Main.getTexts().register("cmd.shipuser.keys", "shipuser;shiparuser");
        Main.getTexts().register("cmd.daily.keys", "daily;diario;prize");
        Main.getTexts().register("cmd.room.keys", "room;quarto;sala");
        Main.getTexts().register("cmd.rooms.keys", "rooms;quartos;hallquartos;toprooms;topquartos");
        Main.getTexts().register("cmd.reloadpermissions.keys", "reloadpermissions");
        Main.getTexts().register("cmd.servericon.keys", "servericon");
        Main.getTexts().register("cmd.kiss.keys", "kiss;beijar;besar");
        Main.getTexts().register("cmd.hug.keys", "hug;abraçar;abracar");
        Main.getTexts().register("cmd.slap.keys", "slap;bater");
        Main.getTexts().register("cmd.reloadtexts.keys", "reloadtexts");
        Main.getTexts().register("cmd.nsfw.keys", "nsfw;hentai");
        Main.getTexts().register("cmd.reloadactivity.keys", "reloadactivity");
        Main.getTexts().register("cmd.whereis.keys", "ondeta;whereis");
        Main.getTexts().register("cmd.limitedrares.keys", "limitedrares;rares;ltd;ltds");
        /// Commands Description
        Main.getTexts().register("cmd.verificar.desc", "Check your account.");
        Main.getTexts().register("cmd.userson.desc", "Get the amount of users online");
        Main.getTexts().register("cmd.userprofile.desc", "Get User Profile");
        Main.getTexts().register("cmd.ping.desc", "Ping? Pong!");
        Main.getTexts().register("cmd.help.desc", "See the list of bot commands");
        Main.getTexts().register("cmd.hallgotw.desc", "Get the ranking of users with the most gotw");
        Main.getTexts().register("cmd.hallevents.desc", "Get the ranking of users with more event points");
        Main.getTexts().register("cmd.halldiamonds.desc", "Get ranking of users with more diamonds");
        Main.getTexts().register("cmd.about.desc", "Get some hotel status");
        Main.getTexts().register("cmd.avatar.desc", "Get an user avatar");
        Main.getTexts().register("cmd.ship.desc", "Ship two users (Discord)");
        Main.getTexts().register("cmd.shipuser.desc", "Ship two users (Hotel)");
        Main.getTexts().register("cmd.daily.desc", "Get your daily prize");
        Main.getTexts().register("cmd.room.desc", "get room information");
        Main.getTexts().register("cmd.rooms.desc", "Get top rooms");
        Main.getTexts().register("cmd.sadbuttrue.desc", "meme");
        Main.getTexts().register("cmd.reloadpermissions.desc", "Reload bot_permissions.");
        Main.getTexts().register("cmd.servericon.desc", "Recebe o ícone do servidor");
        Main.getTexts().register("cmd.kiss.desc", "Beija um usuário");
        Main.getTexts().register("cmd.hug.desc", "Abraça um usuário");
        Main.getTexts().register("cmd.slap.desc", "Bate em um usuário");
        Main.getTexts().register("cmd.reloadtexts.desc", "Reload Texts");
        Main.getTexts().register("cmd.nsfw.desc", "NSFW Hentai");
        Main.getTexts().register("cmd.reloadactivity.desc", "Reload Activity");
        Main.getTexts().register("cmd.whereis.desc", "Where is the furni?");
        Main.getTexts().register("cmd.limitedrares.desc", "Get limited rares");
        /// Commands Syntax
        Main.getTexts().register("cmd.ship.syntax", "<@user>  <@user>");
        Main.getTexts().register("cmd.shipuser.syntax", "<username> <username>");
        Main.getTexts().register("cmd.userprofile.syntax", "<username>");
        Main.getTexts().register("cmd.room.syntax", "<name>");
        Main.getTexts().register("cmd.verificar.syntax", "<code>");
        Main.getTexts().register("cmd.avatar.syntax", "<@user>");
        Main.getTexts().register("cmd.kiss.syntax", "<@user>");
        Main.getTexts().register("cmd.hug.syntax", "<@user>");
        Main.getTexts().register("cmd.slap.syntax", "<@user>");
        Main.getTexts().register("cmd.nsfw.syntax", "<type>");
        Main.getTexts().register("cmd.whereis.syntax", "<furni-name>");
        

    }
}
