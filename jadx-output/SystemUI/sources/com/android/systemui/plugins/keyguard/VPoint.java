package com.android.systemui.plugins.keyguard;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VPoint {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m6212constructorimpl(0);
    private final long data;

    private /* synthetic */ VPoint(long j) {
        this.data = j;
    }

    /* renamed from: abs-fngGk2o, reason: not valid java name */
    public static final long m6208absfngGk2o(long j) {
        return m6213constructorimpl(Math.abs(m6221getXimpl(j)), Math.abs(m6222getYimpl(j)));
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VPoint m6209boximpl(long j) {
        return new VPoint(j);
    }

    /* renamed from: component1-impl, reason: not valid java name */
    public static final int m6210component1impl(long j) {
        return m6221getXimpl(j);
    }

    /* renamed from: component2-impl, reason: not valid java name */
    public static final int m6211component2impl(long j) {
        return m6222getYimpl(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6213constructorimpl(int i, int i2) {
        return m6214constructorimpl(VPointKt.pack(i, i2));
    }

    /* renamed from: div-Hu75qyY, reason: not valid java name */
    public static final long m6215divHu75qyY(long j, int i) {
        return m6213constructorimpl(m6221getXimpl(j) / i, m6222getYimpl(j) / i);
    }

    /* renamed from: div-P4Swj8A, reason: not valid java name */
    public static final long m6216divP4Swj8A(long j, float f) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j) / f, m6222getYimpl(j) / f);
    }

    /* renamed from: div-d2Ar6aY, reason: not valid java name */
    public static final long m6217divd2Ar6aY(long j, long j2) {
        return m6213constructorimpl(m6221getXimpl(j) / m6221getXimpl(j2), m6222getYimpl(j) / m6222getYimpl(j2));
    }

    /* renamed from: div-ity_Jpo, reason: not valid java name */
    public static final long m6218divity_Jpo(long j, long j2) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j) / VPointF.m6276getXimpl(j2), m6222getYimpl(j) / VPointF.m6277getYimpl(j2));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6219equalsimpl(long j, Object obj) {
        return (obj instanceof VPoint) && j == ((VPoint) obj).m6242unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6220equalsimpl0(long j, long j2) {
        return ULong.m10838equalsimpl0(j, j2);
    }

    /* renamed from: getX-impl, reason: not valid java name */
    public static final int m6221getXimpl(long j) {
        return VPointKt.m6315unpackXVKZWuLQ(j);
    }

    /* renamed from: getY-impl, reason: not valid java name */
    public static final int m6222getYimpl(long j) {
        return VPointKt.m6316unpackYVKZWuLQ(j);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6223hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: minus-Hu75qyY, reason: not valid java name */
    public static final long m6224minusHu75qyY(long j, int i) {
        return m6213constructorimpl(m6221getXimpl(j) - i, m6222getYimpl(j) - i);
    }

    /* renamed from: minus-P4Swj8A, reason: not valid java name */
    public static final long m6225minusP4Swj8A(long j, float f) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j) - f, m6222getYimpl(j) - f);
    }

    /* renamed from: minus-d2Ar6aY, reason: not valid java name */
    public static final long m6226minusd2Ar6aY(long j, long j2) {
        return m6213constructorimpl(m6221getXimpl(j) - m6221getXimpl(j2), m6222getYimpl(j) - m6222getYimpl(j2));
    }

    /* renamed from: minus-ity_Jpo, reason: not valid java name */
    public static final long m6227minusity_Jpo(long j, long j2) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j) - VPointF.m6276getXimpl(j2), m6222getYimpl(j) - VPointF.m6277getYimpl(j2));
    }

    /* renamed from: plus-Hu75qyY, reason: not valid java name */
    public static final long m6228plusHu75qyY(long j, int i) {
        return m6213constructorimpl(m6221getXimpl(j) + i, m6222getYimpl(j) + i);
    }

    /* renamed from: plus-P4Swj8A, reason: not valid java name */
    public static final long m6229plusP4Swj8A(long j, float f) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j) + f, m6222getYimpl(j) + f);
    }

    /* renamed from: plus-d2Ar6aY, reason: not valid java name */
    public static final long m6230plusd2Ar6aY(long j, long j2) {
        return m6213constructorimpl(m6221getXimpl(j2) + m6221getXimpl(j), m6222getYimpl(j2) + m6222getYimpl(j));
    }

    /* renamed from: plus-ity_Jpo, reason: not valid java name */
    public static final long m6231plusity_Jpo(long j, long j2) {
        return VPointF.m6262constructorimpl(VPointF.m6276getXimpl(j2) + m6221getXimpl(j), VPointF.m6277getYimpl(j2) + m6222getYimpl(j));
    }

    /* renamed from: swap-fngGk2o, reason: not valid java name */
    public static final long m6232swapfngGk2o(long j) {
        return m6213constructorimpl(m6222getYimpl(j), m6221getXimpl(j));
    }

    /* renamed from: times-Hu75qyY, reason: not valid java name */
    public static final long m6233timesHu75qyY(long j, int i) {
        return m6213constructorimpl(m6221getXimpl(j) * i, m6222getYimpl(j) * i);
    }

    /* renamed from: times-P4Swj8A, reason: not valid java name */
    public static final long m6234timesP4Swj8A(long j, float f) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j) * f, m6222getYimpl(j) * f);
    }

    /* renamed from: times-d2Ar6aY, reason: not valid java name */
    public static final long m6235timesd2Ar6aY(long j, long j2) {
        return m6213constructorimpl(m6221getXimpl(j2) * m6221getXimpl(j), m6222getYimpl(j2) * m6222getYimpl(j));
    }

    /* renamed from: times-ity_Jpo, reason: not valid java name */
    public static final long m6236timesity_Jpo(long j, long j2) {
        return VPointF.m6262constructorimpl(VPointF.m6276getXimpl(j2) * m6221getXimpl(j), VPointF.m6277getYimpl(j2) * m6222getYimpl(j));
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m6237toLongimpl(long j) {
        return j;
    }

    /* renamed from: toPoint-impl, reason: not valid java name */
    public static final Point m6238toPointimpl(long j) {
        return new Point(m6221getXimpl(j), m6222getYimpl(j));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m6239toStringimpl(long j) {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("(", m6221getXimpl(j), m6222getYimpl(j), ", ", ")");
    }

    /* renamed from: toVPointF-ksJYWW8, reason: not valid java name */
    public static final long m6240toVPointFksJYWW8(long j) {
        return VPointF.m6262constructorimpl(m6221getXimpl(j), m6222getYimpl(j));
    }

    public boolean equals(Object obj) {
        return m6219equalsimpl(this.data, obj);
    }

    /* renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m6241getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m6223hashCodeimpl(this.data);
    }

    public String toString() {
        return m6239toStringimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6242unboximpl() {
        return this.data;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: div-HMssJmE, reason: not valid java name */
        public final long m6243divHMssJmE(float f, long j) {
            return VPointF.m6262constructorimpl(f / VPoint.m6221getXimpl(j), f / VPoint.m6222getYimpl(j));
        }

        /* renamed from: div-WzEfZoI, reason: not valid java name */
        public final long m6244divWzEfZoI(int i, long j) {
            return VPoint.m6213constructorimpl(i / VPoint.m6221getXimpl(j), i / VPoint.m6222getYimpl(j));
        }

        /* renamed from: fromLong-Hu75qyY, reason: not valid java name */
        public final long m6245fromLongHu75qyY(long j) {
            return VPoint.m6214constructorimpl(j);
        }

        /* renamed from: getCenter-Hu75qyY, reason: not valid java name */
        public final long m6246getCenterHu75qyY(Rect rect) {
            return VPoint.m6213constructorimpl(rect.centerX(), rect.centerY());
        }

        /* renamed from: getSize-Hu75qyY, reason: not valid java name */
        public final long m6247getSizeHu75qyY(Rect rect) {
            return VPoint.m6213constructorimpl(rect.width(), rect.height());
        }

        /* renamed from: getZERO-fngGk2o, reason: not valid java name */
        public final long m6248getZEROfngGk2o() {
            return VPoint.ZERO;
        }

        /* renamed from: max-9asGRLs, reason: not valid java name */
        public final long m6249max9asGRLs(long j, long j2) {
            return VPoint.m6213constructorimpl(Math.max(VPoint.m6221getXimpl(j), VPoint.m6221getXimpl(j2)), Math.max(VPoint.m6222getYimpl(j), VPoint.m6222getYimpl(j2)));
        }

        /* renamed from: min-9asGRLs, reason: not valid java name */
        public final long m6250min9asGRLs(long j, long j2) {
            return VPoint.m6213constructorimpl(Math.min(VPoint.m6221getXimpl(j), VPoint.m6221getXimpl(j2)), Math.min(VPoint.m6222getYimpl(j), VPoint.m6222getYimpl(j2)));
        }

        /* renamed from: minus-HMssJmE, reason: not valid java name */
        public final long m6251minusHMssJmE(float f, long j) {
            return VPointF.m6262constructorimpl(f - VPoint.m6221getXimpl(j), f - VPoint.m6222getYimpl(j));
        }

        /* renamed from: minus-WzEfZoI, reason: not valid java name */
        public final long m6252minusWzEfZoI(int i, long j) {
            return VPoint.m6213constructorimpl(i - VPoint.m6221getXimpl(j), i - VPoint.m6222getYimpl(j));
        }

        /* renamed from: plus-HMssJmE, reason: not valid java name */
        public final long m6253plusHMssJmE(float f, long j) {
            return VPointF.m6262constructorimpl(VPoint.m6221getXimpl(j) + f, f + VPoint.m6222getYimpl(j));
        }

        /* renamed from: plus-WzEfZoI, reason: not valid java name */
        public final long m6254plusWzEfZoI(int i, long j) {
            return VPoint.m6213constructorimpl(VPoint.m6221getXimpl(j) + i, VPoint.m6222getYimpl(j) + i);
        }

        /* renamed from: times-HMssJmE, reason: not valid java name */
        public final long m6255timesHMssJmE(float f, long j) {
            return VPointF.m6262constructorimpl(VPoint.m6221getXimpl(j) * f, f * VPoint.m6222getYimpl(j));
        }

        /* renamed from: times-WzEfZoI, reason: not valid java name */
        public final long m6256timesWzEfZoI(int i, long j) {
            return VPoint.m6213constructorimpl(VPoint.m6221getXimpl(j) * i, VPoint.m6222getYimpl(j) * i);
        }

        private Companion() {
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6212constructorimpl(int i) {
        return m6213constructorimpl(i, i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6214constructorimpl(long j) {
        return j;
    }
}
