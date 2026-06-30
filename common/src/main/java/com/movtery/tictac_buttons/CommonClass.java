package com.movtery.tictac_buttons;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class CommonClass {
    public static final SoundEvent BUTTON_EVENT = SoundEvent.createVariableRangeEvent(id("button"));
    public static final SoundEvent TAB_BUTTON_EVENT = SoundEvent.createVariableRangeEvent(id("tab_button"));
    public static final SoundEvent SLIDER_EVENT = SoundEvent.createVariableRangeEvent(id("slider"));

    public static void init() {
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Constants.MOD_ID, path);
    }
}