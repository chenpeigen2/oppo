package androidx.compose.ui.graphics.colorspace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RenderIntent {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAbsolute-uksYyKA, reason: not valid java name */
        public final int m3200getAbsoluteuksYyKA() {
            return 3;
        }

        /* renamed from: getPerceptual-uksYyKA, reason: not valid java name */
        public final int m3201getPerceptualuksYyKA() {
            return 0;
        }

        /* renamed from: getRelative-uksYyKA, reason: not valid java name */
        public final int m3202getRelativeuksYyKA() {
            return 1;
        }

        /* renamed from: getSaturation-uksYyKA, reason: not valid java name */
        public final int m3203getSaturationuksYyKA() {
            return 2;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3199toStringimpl(int i) {
        return i == 0 ? "Perceptual" : i == 1 ? "Relative" : i == 2 ? "Saturation" : i == 3 ? "Absolute" : "Unknown";
    }
}
