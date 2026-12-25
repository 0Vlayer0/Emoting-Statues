package statueemotes.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.zigythebird.playeranimcore.animation.Animation;
import io.github.kosmx.emotes.main.mixinFunctions.IPlayerEntity;
import fuzs.strawstatues.common.client.entity.ClientStrawStatue;
import fuzs.strawstatues.common.client.renderer.entity.state.StrawStatueRenderState;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import statueemotes.EmoteState;
import statueemotes.Statues;

@Mixin(value = fuzs.strawstatues.common.client.model.StrawStatueModel.class, remap = false)
public class ModelMixin {

    // Skip the statue's saved limb pose while an emote plays
    @Inject(method = "setupAnim(Lfuzs/strawstatues/common/client/renderer/entity/state/StrawStatueRenderState;)V", at = @At("HEAD"), cancellable = true)
    private void statueemotes$keepEmote(StrawStatueRenderState state, CallbackInfo ci) {
        if (((EmoteState) state).statueemotes$get()) ci.cancel();
    }
}
