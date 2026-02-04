package io.github.lumine1909.nomultiplayerban.mixin;

import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {

    @Inject(
        method = "getMultiplayerDisabledReason",
        at = @At("HEAD"),
        cancellable = true
    )
    private void noBan$getMultiplayerDisabledReason(CallbackInfoReturnable<Component> cir) {
        cir.setReturnValue(null);
        cir.cancel();
    }
}