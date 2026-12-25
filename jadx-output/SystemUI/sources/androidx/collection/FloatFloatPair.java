package androidx.collection;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatFloatPair {
    public long packedValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FloatFloatPair m24boximpl(long j) {
        FloatFloatPair floatFloatPair = new FloatFloatPair();
        floatFloatPair.packedValue = j;
        VarHandle.storeStoreFence();
        return floatFloatPair;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m25constructorimpl(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m26toStringimpl(long j) {
        return "(" + Float.intBitsToFloat((int) (j >> 32)) + ", " + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FloatFloatPair) && this.packedValue == ((FloatFloatPair) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m26toStringimpl(this.packedValue);
    }
}
