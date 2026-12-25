package androidx.compose.material3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FabPosition {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCenter-ERTFSPs, reason: not valid java name */
        public final int m1258getCenterERTFSPs() {
            return 1;
        }

        /* renamed from: getEnd-ERTFSPs, reason: not valid java name */
        public final int m1259getEndERTFSPs() {
            return 2;
        }

        /* renamed from: getEndOverlay-ERTFSPs, reason: not valid java name */
        public final int m1260getEndOverlayERTFSPs() {
            return 3;
        }

        /* renamed from: getStart-ERTFSPs, reason: not valid java name */
        public final int m1261getStartERTFSPs() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1257toStringimpl(int i) {
        return i == 0 ? "FabPosition.Start" : i == 1 ? "FabPosition.Center" : i == 2 ? "FabPosition.End" : "FabPosition.EndOverlay";
    }
}
