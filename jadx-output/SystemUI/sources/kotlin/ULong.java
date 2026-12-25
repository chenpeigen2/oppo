package kotlin;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ULong implements Comparable {
    public static final Companion Companion = new Companion();
    public long data;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ULong m10837boximpl(long j) {
        ULong uLong = new ULong();
        uLong.data = j;
        VarHandle.storeStoreFence();
        return uLong;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m10838equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m10839toStringimpl(long j) {
        return UnsignedKt.ulongToString(j, 10);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.data ^ Long.MIN_VALUE, ((ULong) obj).data ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ULong) && this.data == ((ULong) obj).data;
    }

    public final int hashCode() {
        return Long.hashCode(this.data);
    }

    public String toString() {
        return m10839toStringimpl(this.data);
    }
}
