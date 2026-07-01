package com.movtery.tictac_buttons.mixin.embeddium;

import com.movtery.tictac_buttons.CommonClass;
import com.movtery.tictac_buttons.compatibility.EmbeddiumUtils;
import me.jellysquid.mods.sodium.client.gui.widgets.AbstractWidget;
import me.jellysquid.mods.sodium.client.gui.widgets.FlatButtonWidget;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.sounds.SoundEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.movtery.tictac_buttons.CommonClass.SODIUM_BUTTON_EVENT;
import static com.movtery.tictac_buttons.CommonClass.SODIUM_BUTTON_SELECTED_EVENT;

@Pseudo
@Mixin(value = FlatButtonWidget.class)
public abstract class FlatButtonWidgetMixin extends AbstractWidget {
    @Shadow(remap = false)
    private boolean enabled;
    @Shadow(remap = false)
    private boolean selected;
    @Unique
    private boolean ticTacButtons$isHandled;

    @Inject(method = "render", at = @At("RETURN"))
    private void onRender(GuiGraphics drawContext, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        CommonClass.handleButtons(
                this.enabled && EmbeddiumUtils.isHoveredOrFocused(this),
                ticTacButtons$isHandled,
                ticTacButtons$getSound(),
                (value) -> ticTacButtons$isHandled = value
        );
    }

    @Unique
    private SoundEvent ticTacButtons$getSound() {
        SoundEvent event;
        if (this.selected) {
            event = SODIUM_BUTTON_SELECTED_EVENT;
        } else {
            event = SODIUM_BUTTON_EVENT;
        }
        return event;
    }
}
