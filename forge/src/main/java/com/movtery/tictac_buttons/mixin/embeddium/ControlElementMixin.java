package com.movtery.tictac_buttons.mixin.embeddium;

import com.movtery.tictac_buttons.CommonClass;
import com.movtery.tictac_buttons.compatibility.EmbeddiumUtils;
import me.jellysquid.mods.sodium.client.gui.options.Option;
import me.jellysquid.mods.sodium.client.gui.options.control.ControlElement;
import me.jellysquid.mods.sodium.client.gui.widgets.AbstractWidget;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.movtery.tictac_buttons.CommonClass.SODIUM_CONTROL_EVENT;

@Pseudo
@Mixin(value = ControlElement.class)
public abstract class ControlElementMixin<T> extends AbstractWidget {

    @Shadow(remap = false)
    @Final
    protected Option<T> option;
    @Unique
    private boolean ticTacButtons$isHandled;

    @Inject(method = "render", at = @At("RETURN"))
    private void onRender(GuiGraphics drawContext, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        CommonClass.handleButtons(
                this.option.isAvailable() && EmbeddiumUtils.isHoveredOrFocused(this),
                ticTacButtons$isHandled,
                SODIUM_CONTROL_EVENT,
                (value) -> ticTacButtons$isHandled = value
        );
    }
}
