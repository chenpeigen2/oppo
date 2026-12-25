package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ImageBitmapConfig {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAlpha8-_sVssgQ, reason: not valid java name */
        public final int m3079getAlpha8_sVssgQ() {
            return 1;
        }

        /* renamed from: getArgb8888-_sVssgQ, reason: not valid java name */
        public final int m3080getArgb8888_sVssgQ() {
            return 0;
        }

        /* renamed from: getF16-_sVssgQ, reason: not valid java name */
        public final int m3081getF16_sVssgQ() {
            return 3;
        }

        /* renamed from: getGpu-_sVssgQ, reason: not valid java name */
        public final int m3082getGpu_sVssgQ() {
            return 4;
        }

        /* renamed from: getRgb565-_sVssgQ, reason: not valid java name */
        public final int m3083getRgb565_sVssgQ() {
            return 2;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3078toStringimpl(int i) {
        return i == 0 ? "Argb8888" : i == 1 ? "Alpha8" : i == 2 ? "Rgb565" : i == 3 ? "F16" : i == 4 ? "Gpu" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ImageBitmapConfig) && this.value == ((ImageBitmapConfig) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3078toStringimpl(this.value);
    }
}
