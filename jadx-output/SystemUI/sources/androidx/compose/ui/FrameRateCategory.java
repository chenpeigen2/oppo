package androidx.compose.ui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FrameRateCategory {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        /* renamed from: getDefault-NSsRyOo, reason: not valid java name */
        public final float m2716getDefaultNSsRyOo() {
            return Float.NaN;
        }

        /* renamed from: getHigh-NSsRyOo, reason: not valid java name */
        public final float m2717getHighNSsRyOo() {
            return -4.0f;
        }

        /* renamed from: getNormal-NSsRyOo, reason: not valid java name */
        public final float m2718getNormalNSsRyOo() {
            return -3.0f;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2715toStringimpl(float f) {
        return f == -3.0f ? "Normal" : f == -4.0f ? "High" : "Default";
    }
}
