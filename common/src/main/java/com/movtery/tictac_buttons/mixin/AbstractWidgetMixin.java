package com.movtery.tictac_buttons.mixin;

import com.movtery.tictac_buttons.CommonClass;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.*;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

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
        SoundEvent soundEvent = ticTacButtons$getSound();
        if (soundEvent == null) return;

        CommonClass.handleButtons(
                this.visible && this.active && this.isHoveredOrFocused(),
                ticTacButtons$isHandled,
                soundEvent,
                (value) -> ticTacButtons$isHandled = value
        );
    }

    @Unique
    private @Nullable SoundEvent ticTacButtons$getSound() {
        Object obj = this;
        if (obj instanceof Checkbox) return null;

        SoundEvent event;
        if (obj instanceof AbstractSliderButton) {
            event = SLIDER_EVENT;
        } else if (obj instanceof TabButton) {
            event = TAB_BUTTON_EVENT;
        } else if (obj instanceof AbstractButton) {
            event = BUTTON_EVENT;
        } else return null;

        return event;
    }
}
