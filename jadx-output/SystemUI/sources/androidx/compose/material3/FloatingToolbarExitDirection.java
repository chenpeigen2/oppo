package androidx.compose.material3;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatingToolbarExitDirection {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getBottom-8LIK8-E, reason: not valid java name */
        public final int m1311getBottom8LIK8E() {
            return 0;
        }

        /* renamed from: getEnd-8LIK8-E, reason: not valid java name */
        public final int m1312getEnd8LIK8E() {
            return 3;
        }

        /* renamed from: getStart-8LIK8-E, reason: not valid java name */
        public final int m1313getStart8LIK8E() {
            return 2;
        }

        /* renamed from: getTop-8LIK8-E, reason: not valid java name */
        public final int m1314getTop8LIK8E() {
            return 1;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FloatingToolbarExitDirection m1309boximpl(int i) {
        FloatingToolbarExitDirection floatingToolbarExitDirection = new FloatingToolbarExitDirection();
        floatingToolbarExitDirection.value = i;
        VarHandle.storeStoreFence();
        return floatingToolbarExitDirection;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1310toStringimpl(int i) {
        return i == 0 ? "FloatingToolbarExitDirection.Bottom" : i == 1 ? "FloatingToolbarExitDirection.Top" : i == 2 ? "FloatingToolbarExitDirection.Start" : "FloatingToolbarExitDirection.End";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FloatingToolbarExitDirection) && this.value == ((FloatingToolbarExitDirection) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m1310toStringimpl(this.value);
    }
}
