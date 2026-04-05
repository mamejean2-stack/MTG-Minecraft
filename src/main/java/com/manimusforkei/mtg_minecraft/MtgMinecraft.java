package com.manimusforkei.mtg_minecraft;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MtgMinecraft implements ModInitializer {
	public static final String MOD_ID = "mtg_minecraft";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("MTG Minecraft initialized!");
	}
}
