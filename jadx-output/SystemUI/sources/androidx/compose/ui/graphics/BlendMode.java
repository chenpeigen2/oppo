package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BlendMode {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* renamed from: getClear-0nO6VwU, reason: not valid java name */
        public final int m2939getClear0nO6VwU() {
            return 0;
        }

        /* renamed from: getColor-0nO6VwU, reason: not valid java name */
        public final int m2940getColor0nO6VwU() {
            return 27;
        }

        /* renamed from: getColorBurn-0nO6VwU, reason: not valid java name */
        public final int m2941getColorBurn0nO6VwU() {
            return 19;
        }

        /* renamed from: getColorDodge-0nO6VwU, reason: not valid java name */
        public final int m2942getColorDodge0nO6VwU() {
            return 18;
        }

        /* renamed from: getDarken-0nO6VwU, reason: not valid java name */
        public final int m2943getDarken0nO6VwU() {
            return 16;
        }

        /* renamed from: getDifference-0nO6VwU, reason: not valid java name */
        public final int m2944getDifference0nO6VwU() {
            return 22;
        }

        /* renamed from: getDst-0nO6VwU, reason: not valid java name */
        public final int m2945getDst0nO6VwU() {
            return 2;
        }

        /* renamed from: getDstAtop-0nO6VwU, reason: not valid java name */
        public final int m2946getDstAtop0nO6VwU() {
            return 10;
        }

        /* renamed from: getDstIn-0nO6VwU, reason: not valid java name */
        public final int m2947getDstIn0nO6VwU() {
            return 6;
        }

        /* renamed from: getDstOut-0nO6VwU, reason: not valid java name */
        public final int m2948getDstOut0nO6VwU() {
            return 8;
        }

        /* renamed from: getDstOver-0nO6VwU, reason: not valid java name */
        public final int m2949getDstOver0nO6VwU() {
            return 4;
        }

        /* renamed from: getExclusion-0nO6VwU, reason: not valid java name */
        public final int m2950getExclusion0nO6VwU() {
            return 23;
        }

        /* renamed from: getHardlight-0nO6VwU, reason: not valid java name */
        public final int m2951getHardlight0nO6VwU() {
            return 20;
        }

        /* renamed from: getHue-0nO6VwU, reason: not valid java name */
        public final int m2952getHue0nO6VwU() {
            return 25;
        }

        /* renamed from: getLighten-0nO6VwU, reason: not valid java name */
        public final int m2953getLighten0nO6VwU() {
            return 17;
        }

        /* renamed from: getLuminosity-0nO6VwU, reason: not valid java name */
        public final int m2954getLuminosity0nO6VwU() {
            return 28;
        }

        /* renamed from: getModulate-0nO6VwU, reason: not valid java name */
        public final int m2955getModulate0nO6VwU() {
            return 13;
        }

        /* renamed from: getMultiply-0nO6VwU, reason: not valid java name */
        public final int m2956getMultiply0nO6VwU() {
            return 24;
        }

        /* renamed from: getOverlay-0nO6VwU, reason: not valid java name */
        public final int m2957getOverlay0nO6VwU() {
            return 15;
        }

        /* renamed from: getPlus-0nO6VwU, reason: not valid java name */
        public final int m2958getPlus0nO6VwU() {
            return 12;
        }

        /* renamed from: getSaturation-0nO6VwU, reason: not valid java name */
        public final int m2959getSaturation0nO6VwU() {
            return 26;
        }

        /* renamed from: getScreen-0nO6VwU, reason: not valid java name */
        public final int m2960getScreen0nO6VwU() {
            return 14;
        }

        /* renamed from: getSoftlight-0nO6VwU, reason: not valid java name */
        public final int m2961getSoftlight0nO6VwU() {
            return 21;
        }

        /* renamed from: getSrc-0nO6VwU, reason: not valid java name */
        public final int m2962getSrc0nO6VwU() {
            return 1;
        }

        /* renamed from: getSrcAtop-0nO6VwU, reason: not valid java name */
        public final int m2963getSrcAtop0nO6VwU() {
            return 9;
        }

        /* renamed from: getSrcIn-0nO6VwU, reason: not valid java name */
        public final int m2964getSrcIn0nO6VwU() {
            return 5;
        }

        /* renamed from: getSrcOut-0nO6VwU, reason: not valid java name */
        public final int m2965getSrcOut0nO6VwU() {
            return 7;
        }

        /* renamed from: getSrcOver-0nO6VwU, reason: not valid java name */
        public final int m2966getSrcOver0nO6VwU() {
            return 3;
        }

        /* renamed from: getXor-0nO6VwU, reason: not valid java name */
        public final int m2967getXor0nO6VwU() {
            return 11;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2938toStringimpl(int i) {
        return i == 0 ? "Clear" : i == 1 ? "Src" : i == 2 ? "Dst" : i == 3 ? "SrcOver" : i == 4 ? "DstOver" : i == 5 ? "SrcIn" : i == 6 ? "DstIn" : i == 7 ? "SrcOut" : i == 8 ? "DstOut" : i == 9 ? "SrcAtop" : i == 10 ? "DstAtop" : i == 11 ? "Xor" : i == 12 ? "Plus" : i == 13 ? "Modulate" : i == 14 ? "Screen" : i == 15 ? "Overlay" : i == 16 ? "Darken" : i == 17 ? "Lighten" : i == 18 ? "ColorDodge" : i == 19 ? "ColorBurn" : i == 20 ? "HardLight" : i == 21 ? "Softlight" : i == 22 ? "Difference" : i == 23 ? "Exclusion" : i == 24 ? "Multiply" : i == 25 ? "Hue" : i == 26 ? "Saturation" : i == 27 ? "Color" : i == 28 ? "Luminosity" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BlendMode) && this.value == ((BlendMode) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m2938toStringimpl(this.value);
    }
}
