package androidx.compose.ui.unit;

import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DpKt {
    /* renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m4523DpSizeYgX7TsA(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final float getHeight(DpRect dpRect) {
        throw null;
    }

    public static final long getSize(DpRect dpRect) {
        throw null;
    }

    public static final float getWidth(DpRect dpRect) {
        throw null;
    }

    /* renamed from: lerp-Md-fbLM, reason: not valid java name */
    public static final float m4524lerpMdfbLM(float f, float f2, float f3) {
        return Dp.m4514constructorimpl(MathHelpersKt.lerp(f, f2, f3));
    }

    /* renamed from: takeOrElse-D5KLDUw, reason: not valid java name */
    public static final float m4525takeOrElseD5KLDUw(float f, Function0 function0) {
        return !Float.isNaN(f) ? f : ((Dp) function0.invoke()).value;
    }

    /* renamed from: takeOrElse-gVKV90s, reason: not valid java name */
    public static final long m4526takeOrElsegVKV90s(long j, Function0 function0) {
        return j != 9205357640488583168L ? j : ((DpOffset) function0.invoke()).packedValue;
    }

    /* renamed from: takeOrElse-itqla9I, reason: not valid java name */
    public static final long m4527takeOrElseitqla9I(long j, Function0 function0) {
        return j != 9205357640488583168L ? j : ((DpSize) function0.invoke()).packedValue;
    }
}
