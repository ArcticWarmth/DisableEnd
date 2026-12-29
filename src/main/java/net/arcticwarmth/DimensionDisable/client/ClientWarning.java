package net.arcticwarmth.DimensionDisable.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.LoggerFactory;

import static net.arcticwarmth.DimensionDisable.DimensionDisable.MOD_ID;

public class ClientWarning implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        LoggerFactory.getLogger(MOD_ID).warn("DisableEnd is loaded on your client. This is a server side only mod, you are safe to remove it from you're mods folder.");
    }
}
