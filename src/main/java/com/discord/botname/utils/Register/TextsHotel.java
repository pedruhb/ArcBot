package com.discord.botname.utils.Register;

import com.discord.botname.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;

import java.io.IOException;

public class TextsHotel implements EventListener {

    public static void register() throws IOException {


        /// Hotel Commands
        Main.getTexts().register("cmd.hotel.verify.erroruser", "Nenhum usuário encontrado!");
        Main.getTexts().register("cmd.hotel.verify.errorrole", "ID do cargo de verificado inválido! verifique as configurações do bot.");
        Main.getTexts().register("cmd.hotel.verify.errorchannel", "ID do canal de verificações inválido! verifique as configurações do bot.");
        Main.getTexts().register("cmd.hotel.verify.errorparams", "Use o comando com o seu discord, exemplo: :verificar PedroHB#9569");
        Main.getTexts().register("cmd.hotel.verify.ok", "Você foi verificado com sucesso!");
        Main.getTexts().register("cmd.hotel.verifycode.ok", "Use o comando abaixo no canal de verificação");
        Main.getTexts().register("user.not_verified", "You are not verified!");

        /// Commands
        Emulator.getTexts().register("commands.keys.cmd_bot_reconnect", "bot_reconnect");
        Emulator.getTexts().register("commands.description.cmd_bot_reconnect", ":bot_reconnect");
        Emulator.getTexts().register("commands.keys.cmd_bot_reload", "bot_reload");
        Emulator.getTexts().register("commands.description.cmd_bot_reload", ":bot_reload");
        Emulator.getTexts().register("commands.keys.cmd_bot_verificar_codigo", "verificarcodigo");
        Emulator.getTexts().register("commands.description.cmd_bot_verificar_codigo", ":verificarcodigo");
        Emulator.getTexts().register("commands.keys.cmd_bot_verificar", "verificar");
        Emulator.getTexts().register("commands.description.cmd_bot_verificar", ":verificar");

    }
}
