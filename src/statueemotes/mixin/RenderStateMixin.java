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

@Mixin(value = StrawStatueRenderState.class, remap = false)
public class RenderStateMixin implements EmoteState {

    @Unique private boolean statueemotes$emoting;

    @Unique public void statueemotes$set(boolean emoting) {
        statueemotes$emoting = emoting;
    }

    @Unique public boolean statueemotes$get() {
        return statueemotes$emoting;
    }
}
