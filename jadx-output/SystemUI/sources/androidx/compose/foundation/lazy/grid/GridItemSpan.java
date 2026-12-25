package androidx.compose.foundation.lazy.grid;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GridItemSpan {
    public long packedValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GridItemSpan m557boximpl(long j) {
        GridItemSpan gridItemSpan = new GridItemSpan();
        gridItemSpan.packedValue = j;
        VarHandle.storeStoreFence();
        return gridItemSpan;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m558toStringimpl(long j) {
        return "GridItemSpan(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GridItemSpan) && this.packedValue == ((GridItemSpan) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m558toStringimpl(this.packedValue);
    }
}
