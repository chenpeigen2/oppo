package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ClipOp {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDifference-rtfAjoo, reason: not valid java name */
        public final int m2992getDifferencertfAjoo() {
            return 0;
        }

        /* renamed from: getIntersect-rtfAjoo, reason: not valid java name */
        public final int m2993getIntersectrtfAjoo() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2991toStringimpl(int i) {
        return i == 0 ? "Difference" : i == 1 ? "Intersect" : "Unknown";
    }
}
