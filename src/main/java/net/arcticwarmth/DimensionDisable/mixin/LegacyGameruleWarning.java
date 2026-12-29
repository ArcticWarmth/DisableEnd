package net.arcticwarmth.DimensionDisable.mixin;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.commands.GameRuleCommand;
import net.minecraft.world.level.gamerules.GameRule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.arcticwarmth.DimensionDisable.server.DimensionDisableServer.*;

@Mixin(GameRuleCommand.class)
public class LegacyGameruleWarning {
    @Inject(method = "setRule", at = @At("RETURN"))
    private static <T> void setRule(CommandContext<CommandSourceStack> context, GameRule<T> gameRule, CallbackInfoReturnable<Integer> cir) {
        CommandSourceStack cssource = (CommandSourceStack)context.getSource();
        if (gameRule == DISABLE_END_LEGACY || gameRule == DISABLE_NETHER_LEGACY) {
            cssource.sendSystemMessage(Component.literal("WARNING: The gamerule you have just modified is being replaced by dimension-disable:disable_end or dimension-disable:disable_nether in a future release. Please use the new gamerule to keep your preferences into the future").withStyle(ChatFormatting.YELLOW).withStyle(ChatFormatting.ITALIC));

        }
    }
}
