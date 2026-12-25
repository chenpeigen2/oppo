package androidx.compose.foundation.layout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowInsetsSides {
    public static final int Horizontal;
    public static final int Left;
    public static final int Right;
    public static final Companion Companion = new Companion();
    public static final int Start = 8 | 1;
    public static final int End = 4 | 2;
    public static final int Vertical = 16 | 32;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAllowLeftInLtr-JoeWqyM$foundation_layout, reason: not valid java name */
        public final int m531getAllowLeftInLtrJoeWqyM$foundation_layout() {
            return 8;
        }

        /* renamed from: getAllowLeftInRtl-JoeWqyM$foundation_layout, reason: not valid java name */
        public final int m532getAllowLeftInRtlJoeWqyM$foundation_layout() {
            return 2;
        }

        /* renamed from: getAllowRightInLtr-JoeWqyM$foundation_layout, reason: not valid java name */
        public final int m533getAllowRightInLtrJoeWqyM$foundation_layout() {
            return 4;
        }

        /* renamed from: getAllowRightInRtl-JoeWqyM$foundation_layout, reason: not valid java name */
        public final int m534getAllowRightInRtlJoeWqyM$foundation_layout() {
            return 1;
        }

        /* renamed from: getBottom-JoeWqyM, reason: not valid java name */
        public final int m535getBottomJoeWqyM() {
            return 32;
        }

        /* renamed from: getEnd-JoeWqyM, reason: not valid java name */
        public final int m536getEndJoeWqyM() {
            return WindowInsetsSides.End;
        }

        /* renamed from: getHorizontal-JoeWqyM, reason: not valid java name */
        public final int m537getHorizontalJoeWqyM() {
            return WindowInsetsSides.Horizontal;
        }

        /* renamed from: getLeft-JoeWqyM, reason: not valid java name */
        public final int m538getLeftJoeWqyM() {
            return WindowInsetsSides.Left;
        }

        /* renamed from: getRight-JoeWqyM, reason: not valid java name */
        public final int m539getRightJoeWqyM() {
            return WindowInsetsSides.Right;
        }

        /* renamed from: getStart-JoeWqyM, reason: not valid java name */
        public final int m540getStartJoeWqyM() {
            return WindowInsetsSides.Start;
        }

        /* renamed from: getTop-JoeWqyM, reason: not valid java name */
        public final int m541getTopJoeWqyM() {
            return 16;
        }

        /* renamed from: getVertical-JoeWqyM, reason: not valid java name */
        public final int m542getVerticalJoeWqyM() {
            return WindowInsetsSides.Vertical;
        }
    }

    static {
        int i = 8 | 2;
        Left = i;
        int i2 = 4 | 1;
        Right = i2;
        Horizontal = i | i2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m530toStringimpl(int i) {
        StringBuilder sb = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb2 = new StringBuilder();
        int i2 = Start;
        if ((i & i2) == i2) {
            valueToString_impl$lambda$0$appendPlus(sb2, "Start");
        }
        int i3 = Left;
        if ((i & i3) == i3) {
            valueToString_impl$lambda$0$appendPlus(sb2, "Left");
        }
        if ((i & 16) == 16) {
            valueToString_impl$lambda$0$appendPlus(sb2, "Top");
        }
        int i4 = End;
        if ((i & i4) == i4) {
            valueToString_impl$lambda$0$appendPlus(sb2, "End");
        }
        int i5 = Right;
        if ((i & i5) == i5) {
            valueToString_impl$lambda$0$appendPlus(sb2, "Right");
        }
        if ((i & 32) == 32) {
            valueToString_impl$lambda$0$appendPlus(sb2, "Bottom");
        }
        sb.append(sb2.toString());
        sb.append(')');
        return sb.toString();
    }

    public static final void valueToString_impl$lambda$0$appendPlus(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }
}
