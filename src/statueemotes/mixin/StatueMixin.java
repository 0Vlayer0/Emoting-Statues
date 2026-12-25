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
import statueemotes.LoopingStatue;

@Mixin(value = ClientStrawStatue.class, remap = false)
public class StatueMixin implements LoopingStatue {
    @Unique private boolean statueemotes$looping;
    @Unique private Animation statueemotes$animation;
    @Unique private int statueemotes$idle;

    @Unique public boolean statueemotes$loop() {
        return statueemotes$looping;
    }

    @Unique public void statueemotes$toggleLoop() {
        statueemotes$looping = !statueemotes$looping;
    }

    @Unique public void statueemotes$remember(Animation animation) {
        statueemotes$animation = animation;
        statueemotes$idle = 0;
    }

    @Unique public boolean statueemotes$hasEmote() {
        return statueemotes$animation != null;
    }

    @Inject(method = "tick()V", at = @At("TAIL"))
    private void statueemotes$repeat(CallbackInfo ci) {
        if (!statueemotes$looping || statueemotes$animation == null) return;
        IPlayerEntity self = (IPlayerEntity) (Object) this;
        if (self.isPlayingEmote()) {
            statueemotes$idle = 0;
        } else if (++statueemotes$idle >= 2) {
            statueemotes$idle = 0;
            self.emotecraft$playEmote(statueemotes$animation, Animation.LoopType.PLAY_ONCE, 0, false);
        }
    }


    @Unique private boolean statueemotes$added;

    @Inject(method = "tick()V", at = @At("TAIL"))
    private void statueemotes$track(CallbackInfo ci) {
        if (statueemotes$added) return;
        statueemotes$added = true;
        Statues.add((ClientStrawStatue) (Object) this);
    }
}
