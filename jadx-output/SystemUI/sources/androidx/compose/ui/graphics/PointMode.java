package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PointMode {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getLines-r_lszbg, reason: not valid java name */
        public final int m3127getLinesr_lszbg() {
            return 1;
        }

        /* renamed from: getPoints-r_lszbg, reason: not valid java name */
        public final int m3128getPointsr_lszbg() {
            return 0;
        }

        /* renamed from: getPolygon-r_lszbg, reason: not valid java name */
        public final int m3129getPolygonr_lszbg() {
            return 2;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3126toStringimpl(int i) {
        return i == 0 ? "Points" : i == 1 ? "Lines" : i == 2 ? "Polygon" : "Unknown";
    }
}
