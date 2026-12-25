package androidx.compose.ui.graphics.colorspace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ColorModel {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCmyk-xdoWZVw, reason: not valid java name */
        public final long m3189getCmykxdoWZVw() {
            return 17179869187L;
        }

        /* renamed from: getLab-xdoWZVw, reason: not valid java name */
        public final long m3190getLabxdoWZVw() {
            return 12884901890L;
        }

        /* renamed from: getRgb-xdoWZVw, reason: not valid java name */
        public final long m3191getRgbxdoWZVw() {
            return 12884901888L;
        }

        /* renamed from: getXyz-xdoWZVw, reason: not valid java name */
        public final long m3192getXyzxdoWZVw() {
            return 12884901889L;
        }
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3187equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getComponentCount$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3188toStringimpl(long j) {
        return m3187equalsimpl0(j, 12884901888L) ? "Rgb" : m3187equalsimpl0(j, 12884901889L) ? "Xyz" : m3187equalsimpl0(j, 12884901890L) ? "Lab" : m3187equalsimpl0(j, 17179869187L) ? "Cmyk" : "Unknown";
    }
}
