package de.peachbiscuit174.peachperformanceoptimize.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import de.peachbiscuit174.peachperformanceoptimize.PeachConfig;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
	private List<PlayerInfo> peachperformanceoptimize$cachedInfos;
	private long peachperformanceoptimize$lastRefresh;

	@WrapMethod(method = "getPlayerInfos")
	private List<PlayerInfo> peachperformanceoptimize$cachePlayerInfos(Operation<List<PlayerInfo>> original) {
		long now = Util.getMillis();
		if (!PeachConfig.cacheTabList) {
			peachperformanceoptimize$cachedInfos = null;
			return original.call();
		}
		if (peachperformanceoptimize$cachedInfos == null || now - peachperformanceoptimize$lastRefresh >= 250L) {
			peachperformanceoptimize$cachedInfos = original.call();
			peachperformanceoptimize$lastRefresh = now;
		}
		return peachperformanceoptimize$cachedInfos;
	}

	@Inject(method = "reset", at = @At("HEAD"))
	private void peachperformanceoptimize$clearOnReset(CallbackInfo ci) {
		peachperformanceoptimize$cachedInfos = null;
		peachperformanceoptimize$lastRefresh = 0L;
	}

	@Inject(method = "setVisible", at = @At("HEAD"))
	private void peachperformanceoptimize$clearWhenHidden(boolean visible, CallbackInfo ci) {
		if (!visible) {
			peachperformanceoptimize$cachedInfos = null;
			peachperformanceoptimize$lastRefresh = 0L;
		}
	}
}
