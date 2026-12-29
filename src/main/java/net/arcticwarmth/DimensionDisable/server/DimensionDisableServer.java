package net.arcticwarmth.DimensionDisable.server;

import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.commands.GameRuleCommand;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.gamerules.GameRuleType;
import org.slf4j.LoggerFactory;

import java.util.Optional;

import static net.arcticwarmth.DimensionDisable.DimensionDisable.MOD_ID;

public class DimensionDisableServer implements DedicatedServerModInitializer {
    /**
     * Runs the mod initializer on the dedicated server environment.
     */
    @Override
    public void onInitializeServer() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            if (server.getGameRules().get(DISABLE_END_LEGACY).equals(true) || server.getGameRules().get(DISABLE_NETHER_LEGACY).equals(true)) {
                LoggerFactory.getLogger(MOD_ID).warn("The loaded world is using the gamerule noend:disable_end or noend:disable_nether; these gamerule is being replaced by dimension-disable:disable_end or dimension-disable:disable_nether respectively in a future release. Please use the new gamerule to keep your preferences into the future. This error will be shown until the gamerules have changed.");
            }
        });
    }

    // These are being kept so existing worlds are not broken
    public static final GameRule<Boolean> DISABLE_END_LEGACY = GameRuleBuilder.forBoolean(false).category(GameRuleCategory.PLAYER).buildAndRegister(Identifier.fromNamespaceAndPath("noend", "disable_end"));
    public static final GameRule<Boolean> DISABLE_NETHER_LEGACY = GameRuleBuilder.forBoolean(false).category(GameRuleCategory.PLAYER).buildAndRegister(Identifier.fromNamespaceAndPath("noend", "disable_nether"));

    // Using new mod ID
    public static final GameRule<Boolean> DISABLE_END = GameRuleBuilder.forBoolean(false).category(GameRuleCategory.PLAYER).buildAndRegister(Identifier.fromNamespaceAndPath(MOD_ID, "disable_end"));
    public static final GameRule<Boolean> DISABLE_NETHER = GameRuleBuilder.forBoolean(false).category(GameRuleCategory.PLAYER).buildAndRegister(Identifier.fromNamespaceAndPath(MOD_ID, "disable_nether"));
}