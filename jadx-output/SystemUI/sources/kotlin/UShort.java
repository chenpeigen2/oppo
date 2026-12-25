package kotlin;

import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UShort implements Comparable {
    public static final Companion Companion = new Companion();
    public short data;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m10846boximpl(short s) {
        UShort uShort = new UShort();
        uShort.data = s;
        VarHandle.storeStoreFence();
        return uShort;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m10847toStringimpl(short s) {
        return String.valueOf(s & 65535);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(this.data & 65535, ((UShort) obj).data & 65535);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof UShort) && this.data == ((UShort) obj).data;
    }

    public final int hashCode() {
        return Short.hashCode(this.data);
    }

    public String toString() {
        return m10847toStringimpl(this.data);
    }
}
