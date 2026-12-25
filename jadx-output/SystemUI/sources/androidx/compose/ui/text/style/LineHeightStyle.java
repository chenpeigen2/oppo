package androidx.compose.ui.text.style;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.internal.InlineClassHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LineHeightStyle {
    public static final Companion Companion = new Companion();
    private static final LineHeightStyle Default = new LineHeightStyle(Alignment.Companion.m4439getProportionalPIaL0Z0(), Trim.Companion.m4446getBothEVpEnUU(), Mode.Companion.m4442getFixedlzQqcRY());
    public final float alignment;
    public final int mode;
    public final int trim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Alignment {
        public static final float Bottom;
        public static final float Center;
        public static final Companion Companion = new Companion();
        public static final float Proportional;
        public float topRatio;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getBottom-PIaL0Z0, reason: not valid java name */
            public final float m4437getBottomPIaL0Z0() {
                return Alignment.Bottom;
            }

            /* renamed from: getCenter-PIaL0Z0, reason: not valid java name */
            public final float m4438getCenterPIaL0Z0() {
                return Alignment.Center;
            }

            /* renamed from: getProportional-PIaL0Z0, reason: not valid java name */
            public final float m4439getProportionalPIaL0Z0() {
                return Alignment.Proportional;
            }

            /* renamed from: getTop-PIaL0Z0, reason: not valid java name */
            public final float m4440getTopPIaL0Z0() {
                Companion companion = Alignment.Companion;
                return 0.0f;
            }
        }

        static {
            m4435constructorimpl(0.0f);
            m4435constructorimpl(0.5f);
            Center = 0.5f;
            m4435constructorimpl(-1.0f);
            Proportional = -1.0f;
            m4435constructorimpl(1.0f);
            Bottom = 1.0f;
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static void m4435constructorimpl(float f) {
            if ((0.0f > f || f > 1.0f) && f != -1.0f) {
                InlineClassHelperKt.throwIllegalStateException("topRatio should be in [0..1] range or -1");
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4436toStringimpl(float f) {
            if (f == 0.0f) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f == Center) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f == Proportional) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f == Bottom) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f + ')';
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Alignment) && Float.compare(this.topRatio, ((Alignment) obj).topRatio) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.topRatio);
        }

        public String toString() {
            return m4436toStringimpl(this.topRatio);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LineHeightStyle getDefault() {
            return LineHeightStyle.Default;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Mode {
        public static final Companion Companion = new Companion();
        public int value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getFixed-lzQqcRY, reason: not valid java name */
            public final int m4442getFixedlzQqcRY() {
                return 0;
            }

            /* renamed from: getMinimum-lzQqcRY, reason: not valid java name */
            public final int m4443getMinimumlzQqcRY() {
                return 1;
            }

            /* renamed from: getTight-lzQqcRY, reason: not valid java name */
            public final int m4444getTightlzQqcRY() {
                return 2;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4441toStringimpl(int i) {
            return i == 0 ? "LineHeightStyle.Mode.Fixed" : i == 1 ? "LineHeightStyle.Mode.Minimum" : i == 2 ? "LineHeightStyle.Mode.Tight" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Mode) && this.value == ((Mode) obj).value;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return m4441toStringimpl(this.value);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Trim {
        public static final Companion Companion = new Companion();
        public int value;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getBoth-EVpEnUU, reason: not valid java name */
            public final int m4446getBothEVpEnUU() {
                return 17;
            }

            /* renamed from: getFirstLineTop-EVpEnUU, reason: not valid java name */
            public final int m4447getFirstLineTopEVpEnUU() {
                return 1;
            }

            /* renamed from: getLastLineBottom-EVpEnUU, reason: not valid java name */
            public final int m4448getLastLineBottomEVpEnUU() {
                return 16;
            }

            /* renamed from: getNone-EVpEnUU, reason: not valid java name */
            public final int m4449getNoneEVpEnUU() {
                return 0;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m4445toStringimpl(int i) {
            return i == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i == 17 ? "LineHeightStyle.Trim.Both" : i == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Trim) && this.value == ((Trim) obj).value;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public String toString() {
            return m4445toStringimpl(this.value);
        }
    }

    public LineHeightStyle(float f, int i, int i2) {
        this.alignment = f;
        this.trim = i;
        this.mode = i2;
    }

    /* renamed from: copy-38bxuX8, reason: not valid java name */
    public final LineHeightStyle m4431copy38bxuX8(float f, int i, int i2) {
        return new LineHeightStyle(f, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineHeightStyle)) {
            return false;
        }
        LineHeightStyle lineHeightStyle = (LineHeightStyle) obj;
        return Float.compare(this.alignment, lineHeightStyle.alignment) == 0 && this.trim == lineHeightStyle.trim && this.mode == lineHeightStyle.mode;
    }

    /* renamed from: getAlignment-PIaL0Z0, reason: not valid java name */
    public final float m4432getAlignmentPIaL0Z0() {
        return this.alignment;
    }

    /* renamed from: getMode-lzQqcRY, reason: not valid java name */
    public final int m4433getModelzQqcRY() {
        return this.mode;
    }

    /* renamed from: getTrim-EVpEnUU, reason: not valid java name */
    public final int m4434getTrimEVpEnUU() {
        return this.trim;
    }

    public final int hashCode() {
        return Integer.hashCode(this.mode) + MonoSpline$$ExternalSyntheticOutline0.m(this.trim, Float.hashCode(this.alignment) * 31, 31);
    }

    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) Alignment.m4436toStringimpl(this.alignment)) + ", trim=" + ((Object) Trim.m4445toStringimpl(this.trim)) + ",mode=" + ((Object) Mode.m4441toStringimpl(this.mode)) + ')';
    }

    public LineHeightStyle(float f, int i) {
        this(f, i, Mode.Companion.m4442getFixedlzQqcRY());
    }
}
