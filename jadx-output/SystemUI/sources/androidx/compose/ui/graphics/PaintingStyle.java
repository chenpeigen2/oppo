package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PaintingStyle {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getFill-TiuSbCo, reason: not valid java name */
        public final int m3112getFillTiuSbCo() {
            return 0;
        }

        /* renamed from: getStroke-TiuSbCo, reason: not valid java name */
        public final int m3113getStrokeTiuSbCo() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3111toStringimpl(int i) {
        return i == 0 ? "Fill" : i == 1 ? "Stroke" : "Unknown";
    }
}
