package com.fpslagfix;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FPSLagFix implements ClientModInitializer {
    public static final String MOD_ID = "fpslagfix";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("FPS Lag Fix v1.5 đã tải thành công!");
    }
}

