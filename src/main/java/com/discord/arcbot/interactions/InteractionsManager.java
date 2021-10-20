package com.discord.arcbot.interactions;

import com.discord.arcbot.interactions.items.InteractionDiscordRole;
import com.discord.arcbot.interactions.wireds.WiredConditionHabboHasRole;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.items.ItemInteraction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class InteractionsManager {

    private static final Logger LOGGER = LoggerFactory.getLogger(InteractionsManager.class);

    public  void Handle(){
            Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("discordrole", InteractionDiscordRole.class));
            Emulator.getGameEnvironment().getItemManager().addItemInteraction(new ItemInteraction("wf_cnd_habbo_has_role",  WiredConditionHabboHasRole.class));


        LOGGER.info("[ArcBOT] Loaded InteractionsManager!");
    }
}