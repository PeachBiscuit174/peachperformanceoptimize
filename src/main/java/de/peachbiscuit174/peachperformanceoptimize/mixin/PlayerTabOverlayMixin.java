package de.peachbiscuit174.peachperformanceoptimize.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import de.peachbiscuit174.peachperformanceoptimize.PeachConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/** Berechnet die sortierte Spielerliste höchstens einmal pro Tick. */
@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @Unique
    private List<PlayerInfo> peach$cachedPlayers;

    @Unique
    private int peach$cachedTick;

    @WrapMethod(method = "getPlayerInfos")
    private List<PlayerInfo> peach$cachePlayers(Operation<List<PlayerInfo>> original) {
        if (!PeachConfig.cacheTabList) {
            return original.call();
        }

        // Nur neu sortieren, wenn ein neuer Tick begonnen hat
        int tick = Minecraft.getInstance().gui.getGuiTicks();
        if (peach$cachedPlayers == null || peach$cachedTick != tick) {
            peach$cachedPlayers = original.call();
            peach$cachedTick = tick;
        }
        return peach$cachedPlayers;
    }

    // Verhindert, dass alte Spielerdaten im Speicher bleiben
    @Inject(method = "reset", at = @At("HEAD"))
    private void peach$clearCache(CallbackInfo ci) {
        peach$cachedPlayers = null;
    }
}