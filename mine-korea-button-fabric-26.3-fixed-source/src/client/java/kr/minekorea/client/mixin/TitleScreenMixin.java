package kr.minekorea.client.mixin;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
    @Shadow public int width;
    @Shadow public int height;
    @Shadow protected abstract <T extends AbstractWidget> T addRenderableWidget(T widget);

    @Inject(method = "init", at = @At("TAIL"))
    private void mineKorea$addButton(CallbackInfo ci) {
        int buttonWidth = 200;
        int buttonHeight = 20;
        int x = (this.width - buttonWidth) / 2;
        int y = this.height / 4 + 120;

        Button mineKoreaButton = Button.builder(
                Component.literal("마인 코리아 접속하기"),
                button -> {
                    // Intentionally no action yet. The click behavior will be added later.
                }
        ).bounds(x, y, buttonWidth, buttonHeight).build();

        this.addRenderableWidget(mineKoreaButton);
    }
}
