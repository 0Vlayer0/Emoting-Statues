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

@Mixin(value = fuzs.strawstatues.common.client.renderer.entity.StrawStatueRenderer.class, remap = false)
public class RendererMixin {

    @Inject(method = "extractRenderState(Lfuzs/strawstatues/common/client/entity/ClientStrawStatue;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
    private void statueemotes$mark(ClientStrawStatue statue, AvatarRenderState state, float partialTick, CallbackInfo ci) {
        Statues.add(statue);
        ((EmoteState) state).statueemotes$set(((IPlayerEntity) (Object) statue).isPlayingEmote());
    }
}
