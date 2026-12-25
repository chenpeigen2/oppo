package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TileMode {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getClamp-3opZhB0, reason: not valid java name */
        public final int m3174getClamp3opZhB0() {
            return 0;
        }

        /* renamed from: getDecal-3opZhB0, reason: not valid java name */
        public final int m3175getDecal3opZhB0() {
            return 3;
        }

        /* renamed from: getMirror-3opZhB0, reason: not valid java name */
        public final int m3176getMirror3opZhB0() {
            return 2;
        }

        /* renamed from: getRepeated-3opZhB0, reason: not valid java name */
        public final int m3177getRepeated3opZhB0() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3173toStringimpl(int i) {
        return i == 0 ? "Clamp" : i == 1 ? "Repeated" : i == 2 ? "Mirror" : i == 3 ? "Decal" : "Unknown";
    }
}
