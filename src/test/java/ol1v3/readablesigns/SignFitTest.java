package ol1v3.readablesigns;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import ol1v3.readablesigns.client.SignFit;
import org.junit.jupiter.api.Test;

class SignFitTest {
    @Test
    void emptyAndFullSignsStayAsTheyAre() {
        assertNull(SignFit.fit(new int[]{0, 0, 0, 0}, 10, 90));
        assertNull(SignFit.fit(new int[]{90, 40, 12, 60}, 10, 90));
        assertNull(SignFit.fit(new int[]{20, 0, 0, 20}, 10, 90));
    }

    @Test
    void oneShortLineFillsTheHeight() {
        SignFit.Fit fit = SignFit.fit(new int[]{0, 12, 0, 0}, 10, 90);
        assertNotNull(fit);
        assertEquals(38f / 8f, fit.scale(), 1e-4);
        assertEquals(-1f, fit.centre(), 1e-4);
        assertEquals(-6f, fit.blockCentre(), 1e-4);
    }

    @Test
    void oneLongLineFillsTheWidth() {
        SignFit.Fit fit = SignFit.fit(new int[]{45, 0, 0, 0}, 10, 90);
        assertNotNull(fit);
        assertEquals(2f, fit.scale(), 1e-4);
    }

    @Test
    void twoLinesOnAHangingSign() {
        SignFit.Fit fit = SignFit.fit(new int[]{0, 20, 30, 0}, 9, 60);
        assertNotNull(fit);
        assertEquals(Math.min(60f / 30f, 35f / 17f), fit.scale(), 1e-4);
    }
}
