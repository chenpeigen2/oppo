package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StampedPathEffectStyle {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getMorph-Ypspkwk, reason: not valid java name */
        public final int m3161getMorphYpspkwk() {
            return 2;
        }

        /* renamed from: getRotate-Ypspkwk, reason: not valid java name */
        public final int m3162getRotateYpspkwk() {
            return 1;
        }

        /* renamed from: getTranslate-Ypspkwk, reason: not valid java name */
        public final int m3163getTranslateYpspkwk() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3160toStringimpl(int i) {
        return i == 0 ? "Translate" : i == 1 ? "Rotate" : i == 2 ? "Morph" : "Unknown";
    }
}
