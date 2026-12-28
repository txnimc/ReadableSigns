package ol1v3.readablesigns.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.util.FormattedCharSequence;

/** Applies a {@link SignFit} to the pose the sign's text is about to be drawn with. */
public final class SignTextScaler {
    /** The game's own numbers (SignRenderer), the same for every sign before 1.20. */
    public static final int LINE_HEIGHT = 10, MAX_WIDTH = 90;

    private SignTextScaler() {
    }

    public static void apply(PoseStack pose, Font font, FormattedCharSequence[] lines, int lineHeight, int maxWidth) {
        int[] widths = new int[lines.length];
        for (int i = 0; i < lines.length; i++) widths[i] = font.width(lines[i]);
        SignFit.Fit fit = SignFit.fit(widths, lineHeight, maxWidth);
        if (fit == null) return;
        pose.translate(0f, fit.centre(), 0f);
        pose.scale(fit.scale(), fit.scale(), 1f);
        pose.translate(0f, -fit.blockCentre(), 0f);
    }
}
