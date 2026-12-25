package androidx.compose.ui.input.pointer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PointerEventType {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        /* renamed from: getEnter-7fucELk, reason: not valid java name */
        public final int m3750getEnter7fucELk() {
            return 4;
        }

        /* renamed from: getExit-7fucELk, reason: not valid java name */
        public final int m3751getExit7fucELk() {
            return 5;
        }

        /* renamed from: getMove-7fucELk, reason: not valid java name */
        public final int m3752getMove7fucELk() {
            return 3;
        }

        /* renamed from: getPanEnd-7fucELk, reason: not valid java name */
        public final int m3753getPanEnd7fucELk() {
            return 12;
        }

        /* renamed from: getPanMove-7fucELk, reason: not valid java name */
        public final int m3754getPanMove7fucELk() {
            return 11;
        }

        /* renamed from: getPanStart-7fucELk, reason: not valid java name */
        public final int m3755getPanStart7fucELk() {
            return 10;
        }

        /* renamed from: getPress-7fucELk, reason: not valid java name */
        public final int m3756getPress7fucELk() {
            return 1;
        }

        /* renamed from: getRelease-7fucELk, reason: not valid java name */
        public final int m3757getRelease7fucELk() {
            return 2;
        }

        /* renamed from: getScaleChange-7fucELk, reason: not valid java name */
        public final int m3758getScaleChange7fucELk() {
            return 8;
        }

        /* renamed from: getScaleEnd-7fucELk, reason: not valid java name */
        public final int m3759getScaleEnd7fucELk() {
            return 9;
        }

        /* renamed from: getScaleStart-7fucELk, reason: not valid java name */
        public final int m3760getScaleStart7fucELk() {
            return 7;
        }

        /* renamed from: getScroll-7fucELk, reason: not valid java name */
        public final int m3761getScroll7fucELk() {
            return 6;
        }

        /* renamed from: getUnknown-7fucELk, reason: not valid java name */
        public final int m3762getUnknown7fucELk() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3749toStringimpl(int i) {
        return i == 1 ? "Press" : i == 2 ? "Release" : i == 3 ? "Move" : i == 4 ? "Enter" : i == 5 ? "Exit" : i == 6 ? "Scroll" : i == 7 ? "ScaleStart" : i == 8 ? "ScaleChange" : i == 9 ? "ScaleFinish" : i == 10 ? "PanStart" : i == 11 ? "Pan" : i == 12 ? "PanEnd" : "Unknown";
    }
}
