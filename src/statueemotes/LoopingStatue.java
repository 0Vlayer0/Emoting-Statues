package statueemotes;

import com.zigythebird.playeranimcore.animation.Animation;

/** Per-statue loop setting, added to ClientStrawStatue by StatueMixin. */
public interface LoopingStatue {
    boolean statueemotes$loop();
    void statueemotes$toggleLoop();
    /** Remember the emote to repeat, or null to forget it. */
    void statueemotes$remember(Animation animation);
    boolean statueemotes$hasEmote();
}
