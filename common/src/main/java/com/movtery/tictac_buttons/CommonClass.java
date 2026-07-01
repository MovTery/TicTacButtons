package com.movtery.tictac_buttons;

import com.movtery.tictac_buttons.utils.BooleanConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class CommonClass {
    public static final SoundEvent BUTTON_EVENT = createSound("button");
    public static final SoundEvent TAB_BUTTON_EVENT = createSound("tab_button");
    public static final SoundEvent SLIDER_EVENT = createSound("slider");

    // other mods
    public static final SoundEvent SODIUM_CONTROL_EVENT = createSound("sodium.control");
    public static final SoundEvent SODIUM_BUTTON_EVENT = createSound("sodium.button");
    public static final SoundEvent SODIUM_BUTTON_SELECTED_EVENT = createSound("sodium.button.selected");

    public static void init() {
    }

    public static void handleButtons(
            boolean value,
            boolean handle,
            SoundEvent event,
            BooleanConsumer applyHandleValue
    ) {
        if (value && !handle) {
            playSoundForUI(event);
        }
        applyHandleValue.accept(value);
    }

    public static void playSoundForUI(SoundEvent event) {
        Minecraft.getInstance()
                .getSoundManager()
                .play(SimpleSoundInstance.forUI(event, 1.0f));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Constants.MOD_ID, path);
    }

    private static SoundEvent createSound(String path) {
        return createSound(id(path));
    }

    private static SoundEvent createSound(ResourceLocation rl) {
        return SoundEvent.createVariableRangeEvent(rl);
    }
}