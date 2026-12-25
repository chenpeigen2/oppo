package androidx.compose.material3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TooltipAnchorPosition {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAbove-lOKsHw4, reason: not valid java name */
        public final int m1841getAbovelOKsHw4() {
            return 1;
        }

        /* renamed from: getBelow-lOKsHw4, reason: not valid java name */
        public final int m1842getBelowlOKsHw4() {
            return 2;
        }

        /* renamed from: getEnd-lOKsHw4, reason: not valid java name */
        public final int m1843getEndlOKsHw4() {
            return 6;
        }

        /* renamed from: getLeft-lOKsHw4, reason: not valid java name */
        public final int m1844getLeftlOKsHw4() {
            return 3;
        }

        /* renamed from: getRight-lOKsHw4, reason: not valid java name */
        public final int m1845getRightlOKsHw4() {
            return 4;
        }

        /* renamed from: getStart-lOKsHw4, reason: not valid java name */
        public final int m1846getStartlOKsHw4() {
            return 5;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1840toStringimpl(int i) {
        return i == 1 ? "Above" : i == 2 ? "Below" : i == 3 ? "Left" : i == 4 ? "Right" : i == 5 ? "Start" : i == 6 ? "End" : "Invalid";
    }
}
