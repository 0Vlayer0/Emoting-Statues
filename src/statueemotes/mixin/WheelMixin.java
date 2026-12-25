package statueemotes.mixin;

import io.github.kosmx.emotes.arch.screen.ingame.FastMenuScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import statueemotes.Statues;

@Mixin(value = FastMenuScreen.class, remap = false)
public class WheelMixin {
    @Inject(method = "removed()V", at = @At("TAIL"))
    private void statueemotes$forget(CallbackInfo ci) {
        Statues.menuTarget = null;
    }
}
