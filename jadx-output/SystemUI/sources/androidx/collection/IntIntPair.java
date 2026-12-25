package androidx.collection;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IntIntPair {
    public long packedValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntIntPair m27boximpl(long j) {
        IntIntPair intIntPair = new IntIntPair();
        intIntPair.packedValue = j;
        VarHandle.storeStoreFence();
        return intIntPair;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m28constructorimpl(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m29toStringimpl(long j) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return FloatList$$ExternalSyntheticOutline0.m(sb, (int) (j & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return (obj instanceof IntIntPair) && this.packedValue == ((IntIntPair) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m29toStringimpl(this.packedValue);
    }
}
