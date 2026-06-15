package com.movtery.tictac_buttons.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.movtery.tictac_buttons.CommonClass.BUTTON_SELECTED;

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
        if (
                obj instanceof Checkbox
        ) return;

        if (
                obj instanceof AbstractButton ||
                obj instanceof AbstractSliderButton ||
                obj instanceof TabButton
        ) {
            Minecraft.getInstance()
                    .getSoundManager()
                    .play(SimpleSoundInstance.forUI(BUTTON_SELECTED, 1.0f));
        }
    }
}
