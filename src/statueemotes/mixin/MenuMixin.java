package statueemotes.mixin;

import fuzs.statuemenus.common.api.v1.client.gui.screens.AbstractStatueScreen;
import fuzs.statuemenus.common.api.v1.world.inventory.StatueHolder;
import fuzs.strawstatues.common.client.entity.ClientStrawStatue;
import io.github.kosmx.emotes.arch.screen.ingame.FastMenuScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import statueemotes.LoopCheckbox;
import statueemotes.LoopingStatue;
import statueemotes.Statues;

@Mixin(value = AbstractStatueScreen.class, remap = false)
public abstract class MenuMixin extends Screen {
    @Shadow protected int leftPos;
    @Shadow protected int topPos;
    @Shadow protected int imageHeight;
    @Shadow protected StatueHolder holder;

    @Inject(method = "init()V", at = @At("TAIL"))
    private void statueemotes$addControls(CallbackInfo ci) {
        Object entity = holder.getEntity();
        if (!(entity instanceof ClientStrawStatue statue)) return;
        int y = Math.min(topPos + imageHeight + 4, height - 22);
        Button emote = Button.builder(Component.literal("Play emote"), button -> {
            onClose();
            Statues.menuTarget = statue;
            Minecraft.getInstance().gui.setScreen(new FastMenuScreen(null));
        }).width(100).build();
        emote.setPosition(leftPos, y);
        addRenderableWidget(emote);
        addRenderableWidget(new LoopCheckbox(leftPos + 108, y, (LoopingStatue) (Object) statue));
    }
}
