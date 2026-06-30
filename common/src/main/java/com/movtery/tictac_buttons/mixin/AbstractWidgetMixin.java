package com.movtery.tictac_buttons.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.movtery.tictac_buttons.CommonClass.*;

@Mixin(AbstractWidget.class)
public abstract class AbstractWidgetMixin implements GuiEventListener, Renderable {
    @Shadow
    public boolean active;
    @Shadow
    public boolean visible;
    @Shadow
    public abstract boolean isHoveredOrFocused();

    @Unique
    private boolean ticTacButtons$isHandled;

    @Inject(method = "render", at = @At("RETURN"))
    private void onRender(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (this.visible) {
            ticTacButtons$handleState(
                    this.active && this.isHoveredOrFocused()
            );
        }
    }

    @Unique
    private void ticTacButtons$handleState(boolean value) {
        if (value && !ticTacButtons$isHandled) {
            ticTacButtons$playSound();
        }

        ticTacButtons$isHandled = value;
    }

    @Unique
    private void ticTacButtons$playSound() {
        Object obj = this;
        if (obj instanceof Checkbox) return;

        SoundEvent event;
        if (obj instanceof AbstractSliderButton) {
            event = SLIDER_EVENT;
        } else if (obj instanceof TabButton) {
            event = TAB_BUTTON_EVENT;
        } else if (obj instanceof AbstractButton) {
            event = BUTTON_EVENT;
        } else return;

        Minecraft.getInstance()
                .getSoundManager()
                .play(SimpleSoundInstance.forUI(event, 1.0f));
    }
}
