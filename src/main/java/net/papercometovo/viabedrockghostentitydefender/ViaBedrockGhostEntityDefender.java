package net.papercometovo.viabedrockghostentitydefender;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ViaBedrockGhostEntityDefender implements ModInitializer {
	public static final Logger logger = LoggerFactory.getLogger("viabedrockghostentitydefender");
	@Override
	public void onInitialize() {
		logger.info("Applied ViaBedrockGhostEntityDefender! Now the NPE of hitting ghost entities has been fixed");
	}
}
