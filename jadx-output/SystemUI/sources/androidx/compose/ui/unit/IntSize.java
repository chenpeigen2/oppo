package androidx.compose.ui.unit;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IntSize {
    public static final Companion Companion = new Companion();
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getZero-YbymL2g, reason: not valid java name */
        public final long m4577getZeroYbymL2g() {
            return 0L;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntSize m4573boximpl(long j) {
        IntSize intSize = new IntSize();
        intSize.packedValue = j;
        VarHandle.storeStoreFence();
        return intSize;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m4574equalsimpl(long j, Object obj) {
        return (obj instanceof IntSize) && j == ((IntSize) obj).packedValue;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4575equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4576toStringimpl(long j) {
        return ((int) (j >> 32)) + " x " + ((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        return m4574equalsimpl(this.packedValue, obj);
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m4576toStringimpl(this.packedValue);
    }
}
