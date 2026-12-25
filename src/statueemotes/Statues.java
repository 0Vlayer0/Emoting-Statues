package statueemotes;

import fuzs.strawstatues.common.client.entity.ClientStrawStatue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public final class Statues {
    private static final List<WeakReference<ClientStrawStatue>> ALL = new ArrayList<>();

    /** Statue chosen with the menu button, until the emote wheel closes. */
    public static ClientStrawStatue menuTarget;

    public static void add(ClientStrawStatue statue) {
        for (WeakReference<ClientStrawStatue> ref : ALL) {
            if (ref.get() == statue) return;
        }
        ALL.add(new WeakReference<>(statue));
    }

    /** The statue closest to the middle of the screen, within 8 blocks, or null. */
    public static ClientStrawStatue lookedAt() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return null;
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        ClientStrawStatue best = null;
        double bestScore = 0.85;
        ALL.removeIf(ref -> ref.get() == null || ref.get().isRemoved());
        for (WeakReference<ClientStrawStatue> ref : ALL) {
            ClientStrawStatue s = ref.get();
            if (s == null || s.level() != player.level()) continue;
            Vec3 p = s.position();
            // check feet-to-head at a few heights
            for (double h = 0.2; h < 2.0; h += 0.4) {
                double dx = p.x - eye.x, dy = p.y + h - eye.y, dz = p.z - eye.z;
                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (dist > 8 || dist < 0.01) continue;
                double score = (dx * look.x + dy * look.y + dz * look.z) / dist;
                if (score > bestScore) {
                    bestScore = score;
                    best = s;
                }
            }
        }
        System.out.println("[statueemotes] statues known: " + ALL.size() + ", picked one: " + (best != null));
        return best;
    }
}
