package ol1v3.readablesigns.client;

/**
 * How much a sign's text can grow. The game lays out four lines of a fixed height around the middle of the board
 * and leaves short text small in the middle of it. Here the lines that are written on are measured as one block
 * and that block is scaled up, evenly in both directions, until it is as wide or as tall as four full lines are.
 * A sign that is already full keeps the game's size.
 */
public final class SignFit {
    /** The height of a line of text without the gap to the next one: 7 pixels above the baseline, 1 below. */
    static final int GLYPH_HEIGHT = 8;
    static final int LINES = 4;

    /** The scale, and how far the text moves down (in text pixels) before and after it is scaled. */
    public record Fit(float scale, float centre, float blockCentre) {
    }

    private SignFit() {
    }

    /**
     * @param widths     the width of each line in text pixels, 0 for an empty line
     * @param lineHeight the distance from one line to the next
     * @param maxWidth   the widest a line may be on this sign
     * @return the fit, or null when the text stays as the game draws it
     */
    public static Fit fit(int[] widths, int lineHeight, int maxWidth) {
        int first = -1, last = -1, widest = 0;
        for (int i = 0; i < widths.length; i++) {
            if (widths[i] <= 0) continue;
            if (first < 0) first = i;
            last = i;
            widest = Math.max(widest, widths[i]);
        }
        if (first < 0 || lineHeight <= 0 || maxWidth <= 0) return null;

        float blockHeight = (last - first) * lineHeight + GLYPH_HEIGHT;
        float fullHeight = (LINES - 1) * lineHeight + GLYPH_HEIGHT;
        float scale = Math.min((float) maxWidth / widest, fullHeight / blockHeight);
        if (scale <= 1.01f) return null;

        // the game draws line i at i * lineHeight - 2 * lineHeight
        float top = -LINES * lineHeight / 2f;
        float centre = top + fullHeight / 2f;
        float blockCentre = top + first * lineHeight + blockHeight / 2f;
        return new Fit(scale, centre, blockCentre);
    }
}
