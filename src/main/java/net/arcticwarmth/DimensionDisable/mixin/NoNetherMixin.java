package net.arcticwarmth.DimensionDisable.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.arcticwarmth.DimensionDisable.server.DimensionDisableServer.*;

@Mixin(NetherPortalBlock.class)
public class NoNetherMixin {
    @Inject(method = "entityInside", at = @At("HEAD"), cancellable = true)
    private void injectOnEntityCollision(BlockState state, Level world, BlockPos pos, Entity entity, InsideBlockEffectApplier handler, boolean bl, CallbackInfo ci) {
        MinecraftServer s = world.getServer();
        if (s != null
                && (s.overworld().getGameRules().get(DISABLE_NETHER).equals(true) || s.overworld().getGameRules().get(DISABLE_NETHER_LEGACY).equals(true))
                && world instanceof ServerLevel
                && entity.level().dimension() != Level.NETHER) {
            ci.cancel();
        }
    }
}
