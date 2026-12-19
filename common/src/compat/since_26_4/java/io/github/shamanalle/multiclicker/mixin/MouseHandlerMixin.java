package io.github.shamanalle.multiclicker.mixin;

import net.minecraft.client.MouseHandler;
import net.minecraft.util.SmoothDouble;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.github.shamanalle.multiclicker.MultiClicker;

/** Camera lock on Minecraft 26.4+ (MouseHandler dropped its per-button boolean fields). */
@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Shadow
    private double accumulatedDX;

    @Shadow
    private double accumulatedDY;

    @Shadow
    @Final
    private SmoothDouble smoothTurnX;

    @Shadow
    @Final
    private SmoothDouble smoothTurnY;

    @Inject(method = "turnPlayer", at = @At("HEAD"), cancellable = true)
    private void multiclicker$lockCamera(CallbackInfo ci) {
        MultiClicker mod = MultiClicker.get();
        if (mod != null && mod.clicker().isCameraLocked()) {
            accumulatedDX = 0.0;
            accumulatedDY = 0.0;
            smoothTurnX.reset();
            smoothTurnY.reset();
            ci.cancel();
        }
    }
}
