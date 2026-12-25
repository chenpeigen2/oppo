package androidx.compose.ui.geometry;

import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OffsetKt {
    /* renamed from: lerp-Wko1d7g, reason: not valid java name */
    public static final long m2844lerpWko1d7g(long j, long j2, float f) {
        float fLerp = MathHelpersKt.lerp(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), f);
        float fLerp2 = MathHelpersKt.lerp(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f);
        return (Float.floatToRawIntBits(fLerp) << 32) | (Float.floatToRawIntBits(fLerp2) & 4294967295L);
    }

    /* renamed from: takeOrElse-3MmeM6k, reason: not valid java name */
    public static final long m2845takeOrElse3MmeM6k(long j, Function0 function0) {
        return (9223372034707292159L & j) != 9205357640488583168L ? j : ((Offset) function0.invoke()).packedValue;
    }
}
