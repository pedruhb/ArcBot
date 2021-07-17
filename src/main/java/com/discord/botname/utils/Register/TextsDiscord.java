package com.discord.botname.utils.Register;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;

import java.io.IOException;

public class TextsDiscord implements EventListener {

    public static void register() throws IOException {

        //// Generic
        Main.getTexts().register("generic.success", "Success!");

        /// Channel Counter
        Main.getTexts().register("usercount_text", "Online users: %COUNT%");
        Main.getTexts().register("marketplacecount_text", "Avaiable Items: %COUNT%");

        //// Log's
        Main.getTexts().register("log_started_message", "The emulator was turned on at %DATE%.");
        Main.getTexts().register("log_stopped_message", "The emulator was turned off at %DATE%.");
        Main.getTexts().register("log_take_photo_title", "%USERNAME% comprou uma nova foto!");
        Main.getTexts().register("log_take_photo_description", "Que linda foto!;Que fotogênico :o;Essa foto ficou maravilhosa!;UAU!;Deve ter usado photoshop para ficar tão top assim!;Uma bela paisagem...");
        Main.getTexts().register("log_marketplace.sell.title", "%USERNAME% publicou um item na feira livre!");
        Main.getTexts().register("log_marketplace.buy.title", "%USERNAME% comprou um item na feira livre!");
        Main.getTexts().register("log_marketplace.item", "Item");
        Main.getTexts().register("log_marketplace.price", "Valor");
        Main.getTexts().register("log_marketplace.ltd", "Lote");
        Main.getTexts().register("log_marketplace.ltd.value", "%SELLS% de %STACK%");
        Main.getTexts().register("log_marketplace.seller", "Vendedor");
        Main.getTexts().register("log_marketplace.currency", "diamantes");
        Main.getTexts().register("log_catalog_buy.title", "%USERNAME% realizou uma compra!");
        Main.getTexts().register("log_catalog_buy.item", "Item");
        Main.getTexts().register("log_catalog_buy.amount", "Quantidade");
        Main.getTexts().register("log_catalog_buy.ltd", "Lote");
        Main.getTexts().register("log_catalog_buy.ltd.value", "%SELLS% de %STACK%");
        Main.getTexts().register("log_commands.title", "%USERNAME% utilizou um comando!");
        Main.getTexts().register("log_commands.command", "Comando");
        Main.getTexts().register("log_commands.params", "Params");
        Main.getTexts().register("log_commands.success", "Sucesso?");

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
        Main.getTexts().register("cmd.verify.invalid", "Código de verificação inválido! entre no hotel e use o comando :verificar para obter o seu código.");
        Main.getTexts().register("cmd.verify.success", "Hi %USERNAME%, thanks for verifying your account.");

        /// AboutCommand
        Main.getTexts().register("cmd.about.statistics", "Hotel Statistics");
        Main.getTexts().register("cmd.about.onlines", "Online Users");
        Main.getTexts().register("cmd.about.rooms", "Active Rooms");
        Main.getTexts().register("cmd.about.shop", "Shop");
        Main.getTexts().register("cmd.about.shop.text", "%paginas% páginas e %items% items.");
        Main.getTexts().register("cmd.about.ram", "RAM Usage");
        Main.getTexts().register("cmd.about.cpu", "CPU Cores");
        Main.getTexts().register("cmd.about.totalmemory", "Total Memory");
        Main.getTexts().register("cmd.about.uptime", "Uptime");

        /// DailyCommand
        Main.getTexts().register("cmd.daily_oops", "Oops! try again:");
        Main.getTexts().register("cmd.daily.success", "You have successfully redeemed your daily reward, come back in 24h.");
        Main.getTexts().register("cmd.daily.countdown", "You need to wait %HOURS% hours and %MINUTS% minuts to redeem your daily reward again.");

        /// Currencys
        Main.getTexts().register("currency.diamonds.name", "diamantes");
        Main.getTexts().register("currency.duckets.name", "duckets");
        Main.getTexts().register("currency.credits.name", "credits");
        Main.getTexts().register("currency.gotws.name", "estrelas");
        Main.getTexts().register("events.points.name", "pontos");

        /// Hall Commands
        Main.getTexts().register("hall.gotw.title", "GOTW Points Hall");
        Main.getTexts().register("hall.diamonds.title", "Diamonds Hall");
        Main.getTexts().register("hall.events.title", "Events Hall");
        Main.getTexts().register("help.title", "Commands");

        /// ShipUserCommand
        Main.getTexts().register("cmd.shipuser.argserror", "Você precisa mencionar dois usuários!");
        Main.getTexts().register("cmd.shipuser.1user.error", "Não encontrei o primeiro usuário!");
        Main.getTexts().register("cmd.shipuser.2user.error", "Não encontrei o segundo usuário!");
        Main.getTexts().register("cmd.shipuser.percent", "%USERONE% e %USERTWO% são %LOVE% compativeis!");
        Main.getTexts().register("cmd.shipuser.message.1", "Esse casal jamais daria certo;Hora de passar pra frente!");
        Main.getTexts().register("cmd.shipuser.message.2", "Pode até dar certo.;Vai precisar insistir um pouco...");
        Main.getTexts().register("cmd.shipuser.message.3", "Opa, ou eles já se conhecem, ou o destino sorriu pra eles!");
        Main.getTexts().register("cmd.shipuser.message.4", "Já são um casal perfeito!;Meu casal <3");
        Main.getTexts().register("cmd.shipuser.message", "Aqui está: ");

        /// SadButTrueCommand
        Main.getTexts().register("cmd.sadbuttrue.message.error", "Cade a mensagem do meme?");
        Main.getTexts().register("cmd.sadbuttrue.success", "Aqui está o seu meme");
        Main.getTexts().register("cmd.sadbuttrue.naodefinido", "Não definido");

        /// RoomsCommand
        Main.getTexts().register("cmd.rooms.title", "Top 10 Quartos com mais usuários");

        /// RoomCommand
        Main.getTexts().register("cmd.room.title", "Informações do Quarto");
        Main.getTexts().register("cmd.room.nome", "Nome:");
        Main.getTexts().register("cmd.room.desc", "Descrição");
        Main.getTexts().register("cmd.room.usuarios", "Usuários:");
        Main.getTexts().register("cmd.room.dono", "Dono:");
        Main.getTexts().register("cmd.room.error", "Não encontrei nenhum quarto com este nome.");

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

        /// Commands Description
        Main.getTexts().register("cmd.verificar.desc", "Check your account.");
        Main.getTexts().register("cmd.userson.desc", "Get the amount of users online");
        Main.getTexts().register("cmd.userprofile.desc", "Get User Profile");
        Main.getTexts().register("cmd.ping.desc", "Ping? Pong!");
        Main.getTexts().register("cmd.help.desc", "See the list of bot commands");
        Main.getTexts().register("cmd.hallgotw.desc", "Get the ranking of users with the most gotw");
        Main.getTexts().register("cmd.halleventos.desc", "Get the ranking of users with more event points");
        Main.getTexts().register("cmd.halldiamonds.desc", "Get ranking of users with more diamonds");
        Main.getTexts().register("cmd.about.desc", "Get some hotel status");
        Main.getTexts().register("cmd.avatar.desc", "Get an user avatar");
        Main.getTexts().register("cmd.ship.desc", "Ship two users (Discord)");
        Main.getTexts().register("cmd.shipuser.desc", "Ship two users (Hotel)");
        Main.getTexts().register("cmd.daily.desc", "Obtenha seu prêmio diário");
        Main.getTexts().register("cmd.room.desc", "Obtenha informações de um quarto");
        Main.getTexts().register("cmd.rooms.desc", "Obtenha os quartos mais famosos.");
        Main.getTexts().register("cmd.sadbuttrue.keys", "meme");

        /// Commands Syntax
        Main.getTexts().register("cmd.ship.syntax", "<@user>  <@user>");
        Main.getTexts().register("cmd.shipuser.syntax", "<username> <username>");
        Main.getTexts().register("cmd.userprofile.syntax", "<username>");
        Main.getTexts().register("cmd.rooms.syntax", "<name>");
        Main.getTexts().register("cmd.verificar.syntax", "<code>");



    }
}
