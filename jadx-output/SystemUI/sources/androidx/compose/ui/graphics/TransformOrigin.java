package androidx.compose.ui.graphics;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TransformOrigin {
    public long packedValue;
    public static final Companion Companion = new Companion();
    public static final long Center = TransformOriginKt.TransformOrigin(0.5f, 0.5f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCenter-SzJe1aQ, reason: not valid java name */
        public final long m3184getCenterSzJe1aQ() {
            return TransformOrigin.Center;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TransformOrigin m3179boximpl(long j) {
        TransformOrigin transformOrigin = new TransformOrigin();
        transformOrigin.packedValue = j;
        VarHandle.storeStoreFence();
        return transformOrigin;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3180equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* renamed from: getPivotFractionX-impl, reason: not valid java name */
    public static final float m3181getPivotFractionXimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: getPivotFractionY-impl, reason: not valid java name */
    public static final float m3182getPivotFractionYimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3183toStringimpl(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TransformOrigin) && this.packedValue == ((TransformOrigin) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return m3183toStringimpl(this.packedValue);
    }
}
