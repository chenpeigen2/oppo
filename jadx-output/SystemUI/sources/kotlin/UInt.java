package kotlin;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UInt implements Comparable {
    public static final Companion Companion = new Companion();
    public int data;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UInt m10829boximpl(int i) {
        UInt uInt = new UInt();
        uInt.data = i;
        VarHandle.storeStoreFence();
        return uInt;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m10830toStringimpl(int i) {
        return String.valueOf(i & 4294967295L);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Intrinsics.compare(this.data ^ Integer.MIN_VALUE, ((UInt) obj).data ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof UInt) && this.data == ((UInt) obj).data;
    }

    public final int hashCode() {
        return Integer.hashCode(this.data);
    }

    public String toString() {
        return m10830toStringimpl(this.data);
    }
}
