package com.discord.arcbot.core.Register;

import com.discord.arcbot.Main;
import com.eu.habbo.Emulator;
import com.eu.habbo.plugin.EventListener;

import java.io.IOException;

public class TextsHotel implements EventListener {

    public static void register() throws IOException {


        /// Hotel Commands
        Main.getTexts().register("cmd.hotel.verify.erroruser", "No user found!");
        Main.getTexts().register("cmd.hotel.verify.errorrole", "Invalid Verify Channel ID! Check bot settings.");
        Main.getTexts().register("cmd.hotel.verify.errorchannel", "Invalid Verify Channel ID! Check bot settings.");
        Main.getTexts().register("cmd.hotel.verify.errorparams", "Use the command with your discord, example: :verify PedroHB#9569");
        Main.getTexts().register("cmd.hotel.verify.ok", "You have been successfully verified!");
        Main.getTexts().register("cmd.hotel.verifycode.ok", "Use the command below in the verification channel");
        Main.getTexts().register("user.not_verified", "You are not verified!");
        Main.getTexts().register("cmd.hotel.verify.javerificado", "Você já está verificado.");
        Main.getTexts().register("cmd.hotel.verify.verificado", "Olá %username%, obrigado por se verificar!");
        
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
