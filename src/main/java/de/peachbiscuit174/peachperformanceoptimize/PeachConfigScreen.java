package de.peachbiscuit174.peachperformanceoptimize;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public final class PeachConfigScreen extends Screen {
	private final Screen parent;

	public PeachConfigScreen(Screen parent) {
		super(Component.translatable("peachperformanceoptimize.config.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		int left = this.width / 2 - 155;
		int y = this.height / 2 - 30;
		this.addRenderableWidget(CycleButton.onOffBuilder(PeachConfig.cacheTabList)
			.withTooltip(value -> Tooltip.create(Component.translatable("peachperformanceoptimize.config.cache_tab_list.tooltip")))
			.create(left, y, 310, 20, Component.translatable("peachperformanceoptimize.config.cache_tab_list"),
				(button, value) -> PeachConfig.cacheTabList = value));
		this.addRenderableWidget(CycleButton.onOffBuilder(PeachConfig.limitFpsToRefreshRate)
			.withTooltip(value -> Tooltip.create(Component.translatable("peachperformanceoptimize.config.limit_fps.tooltip")))
			.create(left, y + 26, 310, 20, Component.translatable("peachperformanceoptimize.config.limit_fps"),
				(button, value) -> PeachConfig.limitFpsToRefreshRate = value));
		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
			.bounds(this.width / 2 - 100, y + 62, 200, 20).build());
	}

	@Override
	public void onClose() {
		PeachConfig.save();
		this.minecraft.setScreen(this.parent);
	}
}
