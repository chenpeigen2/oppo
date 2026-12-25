package com.android.mechanics.spec.builder;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EffectPlacement {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: after-IDkGlAI, reason: not valid java name */
        public static long m5252afterIDkGlAI(float f) {
            long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) & 4294967295L);
            EffectPlacement.m5244constructorimpl(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }

        /* renamed from: before-IDkGlAI, reason: not valid java name */
        public static long m5253beforeIDkGlAI(float f) {
            long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(Float.NEGATIVE_INFINITY) & 4294967295L);
            EffectPlacement.m5244constructorimpl(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }

        /* renamed from: between-2wAvMCY, reason: not valid java name */
        public static long m5254between2wAvMCY(float f, float f2) {
            long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
            EffectPlacement.m5244constructorimpl(jFloatToRawIntBits);
            return jFloatToRawIntBits;
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static void m5244constructorimpl(long j) {
        if (Math.abs(m5249getStartimpl(j)) <= Float.MAX_VALUE) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
    }

    /* renamed from: getEnd-impl, reason: not valid java name */
    public static final float m5245getEndimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: getSortOrder-impl$frameworks__libs__systemui__mechanics__android_common__mechanics, reason: not valid java name */
    public static final double m5248x4534d3bc(long j) {
        int iOrdinal = m5250getTypeimpl(j).ordinal();
        if (iOrdinal == 0) {
            return m5249getStartimpl(j);
        }
        if (iOrdinal == 1) {
            return Math.nextAfter(m5249getStartimpl(j), Double.NEGATIVE_INFINITY);
        }
        if (iOrdinal == 2) {
            return Math.nextUp(m5249getStartimpl(j));
        }
        if (iOrdinal == 3) {
            return (m5249getStartimpl(j) + m5245getEndimpl(j)) / 2.0d;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    /* renamed from: getStart-impl, reason: not valid java name */
    public static final float m5249getStartimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: getType-impl, reason: not valid java name */
    public static final EffectPlacemenType m5250getTypeimpl(long j) {
        return Float.isNaN(m5245getEndimpl(j)) ? EffectPlacemenType.At : m5245getEndimpl(j) == Float.NEGATIVE_INFINITY ? EffectPlacemenType.Before : m5245getEndimpl(j) == Float.POSITIVE_INFINITY ? EffectPlacemenType.After : EffectPlacemenType.Between;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5251toStringimpl(long j) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("EffectPlacement(start=", m5249getStartimpl(j), ", end=", m5245getEndimpl(j), ")");
    }
}
