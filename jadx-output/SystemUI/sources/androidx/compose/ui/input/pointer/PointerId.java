package androidx.compose.ui.input.pointer;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PointerId {
    public long value;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ PointerId m3763boximpl(long j) {
        PointerId pointerId = new PointerId();
        pointerId.value = j;
        VarHandle.storeStoreFence();
        return pointerId;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m3764equalsimpl(long j, Object obj) {
        return (obj instanceof PointerId) && j == ((PointerId) obj).value;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3765equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3766toStringimpl(long j) {
        return "PointerId(value=" + j + ')';
    }

    public final boolean equals(Object obj) {
        return m3764equalsimpl(this.value, obj);
    }

    public final long getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return m3766toStringimpl(this.value);
    }
}
