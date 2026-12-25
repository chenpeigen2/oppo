package androidx.compose.ui.focus;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FocusDirection {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDown-dhqQ-8s, reason: not valid java name */
        public final int m2759getDowndhqQ8s() {
            return 6;
        }

        /* renamed from: getEnter-dhqQ-8s, reason: not valid java name */
        public final int m2760getEnterdhqQ8s() {
            return 7;
        }

        /* renamed from: getExit-dhqQ-8s, reason: not valid java name */
        public final int m2761getExitdhqQ8s() {
            return 8;
        }

        /* renamed from: getLeft-dhqQ-8s, reason: not valid java name */
        public final int m2762getLeftdhqQ8s() {
            return 3;
        }

        /* renamed from: getNext-dhqQ-8s, reason: not valid java name */
        public final int m2763getNextdhqQ8s() {
            return 1;
        }

        /* renamed from: getPrevious-dhqQ-8s, reason: not valid java name */
        public final int m2764getPreviousdhqQ8s() {
            return 2;
        }

        /* renamed from: getRight-dhqQ-8s, reason: not valid java name */
        public final int m2765getRightdhqQ8s() {
            return 4;
        }

        /* renamed from: getUp-dhqQ-8s, reason: not valid java name */
        public final int m2766getUpdhqQ8s() {
            return 5;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FocusDirection m2757boximpl(int i) {
        FocusDirection focusDirection = new FocusDirection();
        focusDirection.value = i;
        VarHandle.storeStoreFence();
        return focusDirection;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2758toStringimpl(int i) {
        return i == 1 ? "Next" : i == 2 ? "Previous" : i == 3 ? "Left" : i == 4 ? "Right" : i == 5 ? "Up" : i == 6 ? "Down" : i == 7 ? "Enter" : i == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FocusDirection) && this.value == ((FocusDirection) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m2758toStringimpl(this.value);
    }
}
