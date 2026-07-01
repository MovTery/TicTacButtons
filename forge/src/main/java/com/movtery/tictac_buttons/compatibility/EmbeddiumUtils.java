package com.movtery.tictac_buttons.compatibility;

import me.jellysquid.mods.sodium.client.gui.widgets.AbstractWidget;

public class EmbeddiumUtils {
    public static boolean isHoveredOrFocused(AbstractWidget widget) {
        return widget.isHovered() || widget.isFocused();
    }
}
