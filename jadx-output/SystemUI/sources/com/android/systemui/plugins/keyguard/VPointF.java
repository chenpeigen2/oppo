package com.android.systemui.plugins.keyguard;

import android.graphics.PointF;
import android.graphics.RectF;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VPointF {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m6264constructorimpl(0);
    private final long data;

    private /* synthetic */ VPointF(long j) {
        this.data = j;
    }

    /* renamed from: abs-ksJYWW8, reason: not valid java name */
    public static final long m6257absksJYWW8(long j) {
        return m6262constructorimpl(Math.abs(m6276getXimpl(j)), Math.abs(m6277getYimpl(j)));
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VPointF m6258boximpl(long j) {
        return new VPointF(j);
    }

    /* renamed from: component1-impl, reason: not valid java name */
    public static final float m6259component1impl(long j) {
        return m6276getXimpl(j);
    }

    /* renamed from: component2-impl, reason: not valid java name */
    public static final float m6260component2impl(long j) {
        return m6277getYimpl(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6262constructorimpl(float f, float f2) {
        return m6267constructorimpl(VPointKt.pack(Float.floatToIntBits(f), Float.floatToIntBits(f2)));
    }

    /* renamed from: div-P4Swj8A, reason: not valid java name */
    public static final long m6270divP4Swj8A(long j, int i) {
        float f = i;
        return m6262constructorimpl(m6276getXimpl(j) / f, m6277getYimpl(j) / f);
    }

    /* renamed from: div-hPB5Kcg, reason: not valid java name */
    public static final long m6271divhPB5Kcg(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j) / VPoint.m6221getXimpl(j2), m6277getYimpl(j) / VPoint.m6222getYimpl(j2));
    }

    /* renamed from: div-ity_Jpo, reason: not valid java name */
    public static final long m6272divity_Jpo(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j) / m6276getXimpl(j2), m6277getYimpl(j) / m6277getYimpl(j2));
    }

    /* renamed from: dot-aWL2NMY, reason: not valid java name */
    public static final float m6273dotaWL2NMY(long j, long j2) {
        return (m6277getYimpl(j2) * m6277getYimpl(j)) + (m6276getXimpl(j2) * m6276getXimpl(j));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6274equalsimpl(long j, Object obj) {
        return (obj instanceof VPointF) && j == ((VPointF) obj).m6299unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6275equalsimpl0(long j, long j2) {
        return ULong.m10838equalsimpl0(j, j2);
    }

    /* renamed from: getX-impl, reason: not valid java name */
    public static final float m6276getXimpl(long j) {
        return Float.intBitsToFloat(VPointKt.m6315unpackXVKZWuLQ(j));
    }

    /* renamed from: getY-impl, reason: not valid java name */
    public static final float m6277getYimpl(long j) {
        return Float.intBitsToFloat(VPointKt.m6316unpackYVKZWuLQ(j));
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6278hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: length-impl, reason: not valid java name */
    public static final float m6279lengthimpl(long j) {
        return (float) Math.sqrt(m6280lengthSqimpl(j));
    }

    /* renamed from: lengthSq-impl, reason: not valid java name */
    public static final float m6280lengthSqimpl(long j) {
        return (m6277getYimpl(j) * m6277getYimpl(j)) + (m6276getXimpl(j) * m6276getXimpl(j));
    }

    /* renamed from: minus-P4Swj8A, reason: not valid java name */
    public static final long m6282minusP4Swj8A(long j, int i) {
        float f = i;
        return m6262constructorimpl(m6276getXimpl(j) - f, m6277getYimpl(j) - f);
    }

    /* renamed from: minus-hPB5Kcg, reason: not valid java name */
    public static final long m6283minushPB5Kcg(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j) - VPoint.m6221getXimpl(j2), m6277getYimpl(j) - VPoint.m6222getYimpl(j2));
    }

    /* renamed from: minus-ity_Jpo, reason: not valid java name */
    public static final long m6284minusity_Jpo(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j) - m6276getXimpl(j2), m6277getYimpl(j) - m6277getYimpl(j2));
    }

    /* renamed from: normalize-ksJYWW8, reason: not valid java name */
    public static final long m6285normalizeksJYWW8(long j) {
        float fM6279lengthimpl = m6279lengthimpl(j);
        return m6262constructorimpl(m6276getXimpl(j) / fM6279lengthimpl, m6277getYimpl(j) / fM6279lengthimpl);
    }

    /* renamed from: plus-P4Swj8A, reason: not valid java name */
    public static final long m6287plusP4Swj8A(long j, int i) {
        float f = i;
        return m6262constructorimpl(m6276getXimpl(j) + f, m6277getYimpl(j) + f);
    }

    /* renamed from: plus-hPB5Kcg, reason: not valid java name */
    public static final long m6288plushPB5Kcg(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j) + VPoint.m6221getXimpl(j2), m6277getYimpl(j) + VPoint.m6222getYimpl(j2));
    }

    /* renamed from: plus-ity_Jpo, reason: not valid java name */
    public static final long m6289plusity_Jpo(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j2) + m6276getXimpl(j), m6277getYimpl(j2) + m6277getYimpl(j));
    }

    /* renamed from: swap-ksJYWW8, reason: not valid java name */
    public static final long m6290swapksJYWW8(long j) {
        return m6262constructorimpl(m6277getYimpl(j), m6276getXimpl(j));
    }

    /* renamed from: times-P4Swj8A, reason: not valid java name */
    public static final long m6292timesP4Swj8A(long j, int i) {
        float f = i;
        return m6262constructorimpl(m6276getXimpl(j) * f, m6277getYimpl(j) * f);
    }

    /* renamed from: times-hPB5Kcg, reason: not valid java name */
    public static final long m6293timeshPB5Kcg(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j) * VPoint.m6221getXimpl(j2), m6277getYimpl(j) * VPoint.m6222getYimpl(j2));
    }

    /* renamed from: times-ity_Jpo, reason: not valid java name */
    public static final long m6294timesity_Jpo(long j, long j2) {
        return m6262constructorimpl(m6276getXimpl(j2) * m6276getXimpl(j), m6277getYimpl(j2) * m6277getYimpl(j));
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m6295toLongimpl(long j) {
        return j;
    }

    /* renamed from: toPointF-impl, reason: not valid java name */
    public static final PointF m6296toPointFimpl(long j) {
        return new PointF(m6276getXimpl(j), m6277getYimpl(j));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m6297toStringimpl(long j) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("(", m6276getXimpl(j), ", ", m6277getYimpl(j), ")");
    }

    public boolean equals(Object obj) {
        return m6274equalsimpl(this.data, obj);
    }

    /* renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m6298getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m6278hashCodeimpl(this.data);
    }

    public String toString() {
        return m6297toStringimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6299unboximpl() {
        return this.data;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: div-3VAJFok, reason: not valid java name */
        public final long m6301div3VAJFok(int i, long j) {
            float f = i;
            return VPointF.m6262constructorimpl(f / VPointF.m6276getXimpl(j), f / VPointF.m6277getYimpl(j));
        }

        /* renamed from: fromLong-P4Swj8A, reason: not valid java name */
        public final long m6302fromLongP4Swj8A(long j) {
            return VPointF.m6267constructorimpl(j);
        }

        /* renamed from: getCenter-P4Swj8A, reason: not valid java name */
        public final long m6303getCenterP4Swj8A(RectF rectF) {
            return VPointF.m6262constructorimpl(rectF.centerX(), rectF.centerY());
        }

        /* renamed from: getSize-P4Swj8A, reason: not valid java name */
        public final long m6304getSizeP4Swj8A(RectF rectF) {
            return VPointF.m6262constructorimpl(rectF.width(), rectF.height());
        }

        /* renamed from: getZERO-ksJYWW8, reason: not valid java name */
        public final long m6305getZEROksJYWW8() {
            return VPointF.ZERO;
        }

        /* renamed from: max-GUw2cu0, reason: not valid java name */
        public final long m6306maxGUw2cu0(long j, long j2) {
            return VPointF.m6262constructorimpl(Math.max(VPointF.m6276getXimpl(j), VPointF.m6276getXimpl(j2)), Math.max(VPointF.m6277getYimpl(j), VPointF.m6277getYimpl(j2)));
        }

        /* renamed from: min-GUw2cu0, reason: not valid java name */
        public final long m6307minGUw2cu0(long j, long j2) {
            return VPointF.m6262constructorimpl(Math.min(VPointF.m6276getXimpl(j), VPointF.m6276getXimpl(j2)), Math.min(VPointF.m6277getYimpl(j), VPointF.m6277getYimpl(j2)));
        }

        /* renamed from: minus-3VAJFok, reason: not valid java name */
        public final long m6309minus3VAJFok(int i, long j) {
            float f = i;
            return VPointF.m6262constructorimpl(f - VPointF.m6276getXimpl(j), f - VPointF.m6277getYimpl(j));
        }

        /* renamed from: plus-3VAJFok, reason: not valid java name */
        public final long m6310plus3VAJFok(float f, long j) {
            return VPointF.m6262constructorimpl(VPointF.m6276getXimpl(j) + f, VPointF.m6277getYimpl(j) + f);
        }

        /* renamed from: times-3VAJFok, reason: not valid java name */
        public final long m6312times3VAJFok(int i, long j) {
            float f = i;
            return VPointF.m6262constructorimpl(VPointF.m6276getXimpl(j) * f, VPointF.m6277getYimpl(j) * f);
        }

        private Companion() {
        }

        /* renamed from: times-3VAJFok, reason: not valid java name */
        public final long m6311times3VAJFok(float f, long j) {
            return VPointF.m6262constructorimpl(VPointF.m6276getXimpl(j) * f, VPointF.m6277getYimpl(j) * f);
        }

        /* renamed from: div-3VAJFok, reason: not valid java name */
        public final long m6300div3VAJFok(float f, long j) {
            return VPointF.m6262constructorimpl(f / VPointF.m6276getXimpl(j), f / VPointF.m6277getYimpl(j));
        }

        /* renamed from: minus-3VAJFok, reason: not valid java name */
        public final long m6308minus3VAJFok(float f, long j) {
            return VPointF.m6262constructorimpl(f - VPointF.m6276getXimpl(j), f - VPointF.m6277getYimpl(j));
        }
    }

    /* renamed from: div-P4Swj8A, reason: not valid java name */
    public static final long m6269divP4Swj8A(long j, float f) {
        return m6262constructorimpl(m6276getXimpl(j) / f, m6277getYimpl(j) / f);
    }

    /* renamed from: minus-P4Swj8A, reason: not valid java name */
    public static final long m6281minusP4Swj8A(long j, float f) {
        return m6262constructorimpl(m6276getXimpl(j) - f, m6277getYimpl(j) - f);
    }

    /* renamed from: plus-P4Swj8A, reason: not valid java name */
    public static final long m6286plusP4Swj8A(long j, float f) {
        return m6262constructorimpl(m6276getXimpl(j) + f, m6277getYimpl(j) + f);
    }

    /* renamed from: times-P4Swj8A, reason: not valid java name */
    public static final long m6291timesP4Swj8A(long j, float f) {
        return m6262constructorimpl(m6276getXimpl(j) * f, m6277getYimpl(j) * f);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6268constructorimpl(PointF pointF) {
        return m6262constructorimpl(pointF.x, pointF.y);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6264constructorimpl(int i) {
        return m6261constructorimpl(i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6261constructorimpl(float f) {
        return m6262constructorimpl(f, f);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6266constructorimpl(int i, int i2) {
        return m6262constructorimpl(i, i2);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6265constructorimpl(int i, float f) {
        return m6262constructorimpl(i, f);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6263constructorimpl(float f, int i) {
        return m6262constructorimpl(f, i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6267constructorimpl(long j) {
        return j;
    }
}
