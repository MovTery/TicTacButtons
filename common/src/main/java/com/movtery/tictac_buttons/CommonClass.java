package com.movtery.tictac_buttons;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class CommonClass {
    public static final SoundEvent BUTTON_SELECTED = SoundEvent.createVariableRangeEvent(id("button_selected"));

    public static void init() {
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Constants.MOD_ID, path);
    }
}