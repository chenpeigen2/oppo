package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.unit.Density;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InlineDensity {
    public static final Companion Companion = new Companion();
    public static final long Unspecified = (Float.floatToRawIntBits(Float.NaN) << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getUnspecified-L26CHvs, reason: not valid java name */
        public final long m923getUnspecifiedL26CHvs() {
            return InlineDensity.Unspecified;
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m921constructorimpl(Density density) {
        float density2 = density.getDensity();
        float fontScale = density.getFontScale();
        return (Float.floatToRawIntBits(density2) << 32) | (Float.floatToRawIntBits(fontScale) & 4294967295L);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m922toStringimpl(long j) {
        return "InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
    }
}
