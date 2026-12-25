package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FilterQuality {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getHigh-f-v9h1I, reason: not valid java name */
        public final int m3055getHighfv9h1I() {
            return 3;
        }

        /* renamed from: getLow-f-v9h1I, reason: not valid java name */
        public final int m3056getLowfv9h1I() {
            return 1;
        }

        /* renamed from: getMedium-f-v9h1I, reason: not valid java name */
        public final int m3057getMediumfv9h1I() {
            return 2;
        }

        /* renamed from: getNone-f-v9h1I, reason: not valid java name */
        public final int m3058getNonefv9h1I() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3054toStringimpl(int i) {
        return i == 0 ? "None" : i == 1 ? "Low" : i == 2 ? "Medium" : i == 3 ? "High" : "Unknown";
    }
}
