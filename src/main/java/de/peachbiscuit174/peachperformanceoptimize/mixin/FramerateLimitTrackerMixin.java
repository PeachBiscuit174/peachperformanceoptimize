package de.peachbiscuit174.peachperformanceoptimize.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import de.peachbiscuit174.peachperformanceoptimize.PeachConfig;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FramerateLimitTracker.class)
public abstract class FramerateLimitTrackerMixin {
	private int peachperformanceoptimize$refreshRate;
	private long peachperformanceoptimize$lastRefreshCheck;

	@ModifyReturnValue(method = "getFramerateLimit", at = @At("RETURN"))
	private int peachperformanceoptimize$limitToMonitorRate(int original) {
		if (!PeachConfig.limitFpsToRefreshRate) {
			return original;
		}
		long now = Util.getMillis();
		if (now - peachperformanceoptimize$lastRefreshCheck >= 1000L) {
			peachperformanceoptimize$refreshRate = Minecraft.getInstance().getWindow().getRefreshRate();
			peachperformanceoptimize$lastRefreshCheck = now;
		}
		if (peachperformanceoptimize$refreshRate < 30) {
			return original;
		}
		return Math.min(original, peachperformanceoptimize$refreshRate);
	}
}
