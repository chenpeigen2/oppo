package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ColorFilter {
    public static final Companion Companion = new Companion();
    private final android.graphics.ColorFilter nativeColorFilter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: colorMatrix-jHG-Opc, reason: not valid java name */
        public final ColorFilter m3034colorMatrixjHGOpc(float[] fArr) {
            return new ColorMatrixColorFilter(fArr, AndroidColorFilter_androidKt.m2897actualColorMatrixColorFilterjHGOpc(fArr));
        }

        /* renamed from: lighting--OWjLjI, reason: not valid java name */
        public final ColorFilter m3035lightingOWjLjI(long j, long j2) {
            return new LightingColorFilter(j, j2, AndroidColorFilter_androidKt.m2898actualLightingColorFilterOWjLjI(j, j2));
        }

        /* renamed from: tint-xETnrds, reason: not valid java name */
        public final ColorFilter m3036tintxETnrds(long j, int i) {
            return new BlendModeColorFilter(j, i, AndroidColorFilter_androidKt.m2899actualTintColorFilterxETnrds(j, i));
        }
    }

    public ColorFilter(android.graphics.ColorFilter colorFilter) {
        this.nativeColorFilter = colorFilter;
    }

    public final android.graphics.ColorFilter getNativeColorFilter$ui_graphics() {
        return this.nativeColorFilter;
    }
}
