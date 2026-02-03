package com.playerhead;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlayerHeadMod implements ModInitializer {
    public static final String MOD_ID = "playerhead";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Player Head Drops loaded");
    }
}
