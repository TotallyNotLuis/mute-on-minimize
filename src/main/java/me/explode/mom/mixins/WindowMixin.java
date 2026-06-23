package me.explode.mom.mixins;

import com.mojang.blaze3d.platform.Window;
import me.explode.mom.MuteOnMinimize;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Window.class)
public class WindowMixin {

    @Unique
    private boolean mom$keepingItDown = false;

    @Unique
    private Double mom$storedMasterVolume = 1D;

    @Inject(method = "onFocus", at = @At("TAIL"))
    private void onFocus(long handle, boolean focused, CallbackInfo ci) {
        var so = Minecraft.getInstance().options.getSoundSourceOptionInstance(SoundSource.MASTER);

        // If the game is unmuted, but should be muted, we mute it.
        if (!mom$keepingItDown && MuteOnMinimize.shouldKeepItDown()) {
            mom$keepingItDown = true;

            mom$storedMasterVolume = so.get();
            so.set(0D);
        }

        // Otherwise, if the game is muted, but should be unmuted, we unmute.
        else if (mom$keepingItDown && !MuteOnMinimize.shouldKeepItDown()) {
            mom$keepingItDown = false;

            so.set(mom$storedMasterVolume);
        }
    }
}
