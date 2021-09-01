package com.discord.arcbot.interactions;

import com.discord.arcbot.interactions.items.InteractionDiscordRole;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class InteractionsManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(InteractionsManager.class);

    public  void Handle(){
            Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("discordrole", InteractionDiscordRole.class));
        
        LOGGER.info("[ArcBOT] Loaded InteractionsManager!");
    }
}