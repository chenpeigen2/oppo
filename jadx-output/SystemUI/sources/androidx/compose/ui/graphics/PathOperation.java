package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PathOperation {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDifference-b3I0S0c, reason: not valid java name */
        public final int m3121getDifferenceb3I0S0c() {
            return 0;
        }

        /* renamed from: getIntersect-b3I0S0c, reason: not valid java name */
        public final int m3122getIntersectb3I0S0c() {
            return 1;
        }

        /* renamed from: getReverseDifference-b3I0S0c, reason: not valid java name */
        public final int m3123getReverseDifferenceb3I0S0c() {
            return 4;
        }

        /* renamed from: getUnion-b3I0S0c, reason: not valid java name */
        public final int m3124getUnionb3I0S0c() {
            return 2;
        }

        /* renamed from: getXor-b3I0S0c, reason: not valid java name */
        public final int m3125getXorb3I0S0c() {
            return 3;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3120toStringimpl(int i) {
        return i == 0 ? "Difference" : i == 1 ? "Intersect" : i == 2 ? "Union" : i == 3 ? "Xor" : i == 4 ? "ReverseDifference" : "Unknown";
    }
}
