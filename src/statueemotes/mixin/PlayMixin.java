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

@Mixin(value = io.github.kosmx.emotes.main.network.ClientEmotePlay.class, remap = false)
public class PlayMixin {

    @Inject(method = "clientStartLocalEmote(Lcom/zigythebird/playeranimcore/animation/Animation;F)Z", at = @At("HEAD"), cancellable = true)
    private static void statueemotes$start(Animation animation, float tick, CallbackInfoReturnable<Boolean> cir) {
        ClientStrawStatue chosen = Statues.menuTarget;
        boolean fromMenu = chosen != null && !chosen.isRemoved();
        ClientStrawStatue statue = fromMenu ? chosen : Statues.lookedAt();
        if (statue == null) return;
        LoopingStatue looping = (LoopingStatue) (Object) statue;
        // Play once and let StatueMixin restart it while Loop is ticked
        Animation.LoopType type = fromMenu || looping.statueemotes$loop() ? Animation.LoopType.PLAY_ONCE : Animation.LoopType.DEFAULT;
        ((IPlayerEntity) (Object) statue).emotecraft$playEmote(animation, type, tick, false);
        looping.statueemotes$remember(animation);
        cir.setReturnValue(true);
    }

    @Inject(method = "clientStopLocalEmote()Z", at = @At("HEAD"), cancellable = true)
    private static void statueemotes$stop(CallbackInfoReturnable<Boolean> cir) {
        ClientStrawStatue statue = Statues.lookedAt();
        if (statue == null) return;
        LoopingStatue looping = (LoopingStatue) (Object) statue;
        if (!looping.statueemotes$hasEmote() && !((IPlayerEntity) (Object) statue).isPlayingEmote()) return;
        looping.statueemotes$remember(null);
        ((IPlayerEntity) (Object) statue).stopEmote();
        cir.setReturnValue(true);
    }
}
