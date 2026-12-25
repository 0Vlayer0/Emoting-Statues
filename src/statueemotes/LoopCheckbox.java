package statueemotes;

import fuzs.statuemenus.common.api.v1.client.gui.components.CheckboxTextButton;
import net.minecraft.network.chat.Component;

public class LoopCheckbox extends CheckboxTextButton {
    private final LoopingStatue statue;

    public LoopCheckbox(int x, int y, LoopingStatue statue) {
        super(x, y, 70, 20, button -> statue.statueemotes$toggleLoop(), Component.literal("Loop"));
        this.statue = statue;
    }

    @Override
    protected boolean isTicked() {
        return statue.statueemotes$loop();
    }
}
