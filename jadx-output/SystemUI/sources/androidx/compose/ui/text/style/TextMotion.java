package androidx.compose.ui.text.style;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextMotion {
    private static final TextMotion Animated;
    public static final Companion Companion = new Companion();
    private static final TextMotion Static;
    public final int linearity;
    public final boolean subpixelTextPositioning;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final TextMotion getAnimated() {
            return TextMotion.Animated;
        }

        public final TextMotion getStatic() {
            return TextMotion.Static;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Linearity {
        public static final Companion Companion = new Companion();
        public int value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getFontHinting-4e0Vf04, reason: not valid java name */
            public final int m4475getFontHinting4e0Vf04() {
                return 2;
            }

            /* renamed from: getLinear-4e0Vf04, reason: not valid java name */
            public final int m4476getLinear4e0Vf04() {
                return 1;
            }

            /* renamed from: getNone-4e0Vf04, reason: not valid java name */
            public final int m4477getNone4e0Vf04() {
                return 3;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4474toStringimpl(int i) {
            return i == 1 ? "Linearity.Linear" : i == 2 ? "Linearity.FontHinting" : i == 3 ? "Linearity.None" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Linearity) && this.value == ((Linearity) obj).value;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return m4474toStringimpl(this.value);
        }
    }

    static {
        Linearity.Companion companion = Linearity.Companion;
        Static = new TextMotion(companion.m4475getFontHinting4e0Vf04(), false);
        Animated = new TextMotion(companion.m4476getLinear4e0Vf04(), true);
    }

    public TextMotion(int i, boolean z) {
        this.linearity = i;
        this.subpixelTextPositioning = z;
    }

    /* renamed from: copy-JdDtMQo$ui_text, reason: not valid java name */
    public final TextMotion m4472copyJdDtMQo$ui_text(int i, boolean z) {
        return new TextMotion(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextMotion)) {
            return false;
        }
        TextMotion textMotion = (TextMotion) obj;
        return this.linearity == textMotion.linearity && this.subpixelTextPositioning == textMotion.subpixelTextPositioning;
    }

    /* renamed from: getLinearity-4e0Vf04$ui_text, reason: not valid java name */
    public final int m4473getLinearity4e0Vf04$ui_text() {
        return this.linearity;
    }

    public final boolean getSubpixelTextPositioning$ui_text() {
        return this.subpixelTextPositioning;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.subpixelTextPositioning) + (Integer.hashCode(this.linearity) * 31);
    }

    public String toString() {
        return equals(Static) ? "TextMotion.Static" : equals(Animated) ? "TextMotion.Animated" : "Invalid";
    }
}
