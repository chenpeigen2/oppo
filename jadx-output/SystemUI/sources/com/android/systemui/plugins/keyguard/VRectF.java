package com.android.systemui.plugins.keyguard;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Half;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VRectF {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m6344constructorimpl(0.0f, 0.0f, 0.0f, 0.0f);
    private final long data;

    private /* synthetic */ VRectF(long j) {
        this.data = j;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VRectF m6343boximpl(long j) {
        return new VRectF(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6344constructorimpl(float f, float f2, float f3, float f4) {
        Companion companion = Companion;
        return m6345constructorimpl(VRectKt.pack(companion.toBits(f), companion.toBits(f2), companion.toBits(f3), companion.toBits(f4)));
    }

    /* renamed from: contains-PjKhEfY, reason: not valid java name */
    public static final boolean m6349containsPjKhEfY(long j, long j2) {
        return m6357getLeftimpl(j) < ((float) VPoint.m6221getXimpl(j2)) && ((float) VPoint.m6221getXimpl(j2)) < m6358getRightimpl(j) && m6360getTopimpl(j) < ((float) VPoint.m6222getYimpl(j2)) && ((float) VPoint.m6222getYimpl(j2)) < m6354getBottomimpl(j);
    }

    /* renamed from: contains-aWL2NMY, reason: not valid java name */
    public static final boolean m6350containsaWL2NMY(long j, long j2) {
        return m6357getLeftimpl(j) < VPointF.m6276getXimpl(j2) && VPointF.m6276getXimpl(j2) < m6358getRightimpl(j) && m6360getTopimpl(j) < VPointF.m6277getYimpl(j2) && VPointF.m6277getYimpl(j2) < m6354getBottomimpl(j);
    }

    /* renamed from: contains-k-4lQ0M, reason: not valid java name */
    public static final boolean m6351containsk4lQ0M(long j, long j2) {
        int i = (int) (j2 >> 32);
        if (m6357getLeftimpl(j) >= Float.intBitsToFloat(i) || Float.intBitsToFloat(i) >= m6358getRightimpl(j)) {
            return false;
        }
        int i2 = (int) (j2 & 4294967295L);
        return m6360getTopimpl(j) < Float.intBitsToFloat(i2) && Float.intBitsToFloat(i2) < m6354getBottomimpl(j);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6352equalsimpl(long j, Object obj) {
        return (obj instanceof VRectF) && j == ((VRectF) obj).m6367unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6353equalsimpl0(long j, long j2) {
        return ULong.m10838equalsimpl0(j, j2);
    }

    /* renamed from: getBottom-impl, reason: not valid java name */
    public static final float m6354getBottomimpl(long j) {
        return Companion.fromBits(VRectKt.m6376unpackBottomVKZWuLQ(j));
    }

    /* renamed from: getCenter-ksJYWW8, reason: not valid java name */
    public static final long m6355getCenterksJYWW8(long j) {
        return VPointF.m6289plusity_Jpo(VPointF.m6262constructorimpl(m6357getLeftimpl(j), m6360getTopimpl(j)), VPointF.m6269divP4Swj8A(m6359getSizeksJYWW8(j), 2.0f));
    }

    /* renamed from: getHeight-impl, reason: not valid java name */
    public static final float m6356getHeightimpl(long j) {
        return m6354getBottomimpl(j) - m6360getTopimpl(j);
    }

    /* renamed from: getLeft-impl, reason: not valid java name */
    public static final float m6357getLeftimpl(long j) {
        return Companion.fromBits(VRectKt.m6377unpackLeftVKZWuLQ(j));
    }

    /* renamed from: getRight-impl, reason: not valid java name */
    public static final float m6358getRightimpl(long j) {
        return Companion.fromBits(VRectKt.m6378unpackRightVKZWuLQ(j));
    }

    /* renamed from: getSize-ksJYWW8, reason: not valid java name */
    public static final long m6359getSizeksJYWW8(long j) {
        return VPointF.m6262constructorimpl(m6361getWidthimpl(j), m6356getHeightimpl(j));
    }

    /* renamed from: getTop-impl, reason: not valid java name */
    public static final float m6360getTopimpl(long j) {
        return Companion.fromBits(VRectKt.m6379unpackTopVKZWuLQ(j));
    }

    /* renamed from: getWidth-impl, reason: not valid java name */
    public static final float m6361getWidthimpl(long j) {
        return m6358getRightimpl(j) - m6357getLeftimpl(j);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6362hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m6363toLongimpl(long j) {
        return j;
    }

    /* renamed from: toRectF-impl, reason: not valid java name */
    public static final RectF m6364toRectFimpl(long j) {
        return new RectF(m6357getLeftimpl(j), m6360getTopimpl(j), m6358getRightimpl(j), m6354getBottomimpl(j));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m6365toStringimpl(long j) {
        float fM6357getLeftimpl = m6357getLeftimpl(j);
        float fM6360getTopimpl = m6360getTopimpl(j);
        return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("(", fM6357getLeftimpl, ", ", fM6360getTopimpl, ") -> ("), m6358getRightimpl(j), ", ", m6354getBottomimpl(j), ")");
    }

    public boolean equals(Object obj) {
        return m6352equalsimpl(this.data, obj);
    }

    /* renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m6366getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m6362hashCodeimpl(this.data);
    }

    public String toString() {
        return m6365toStringimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6367unboximpl() {
        return this.data;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"HalfFloat"})
        public final float fromBits(short s) {
            return Half.toFloat(Half.intBitsToHalf(s));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final short toBits(float f) {
            return Half.halfToShortBits(Half.toHalf(f));
        }

        /* renamed from: fromCenter-xhIAdCI, reason: not valid java name */
        public final long m6368fromCenterxhIAdCI(long j, long j2) {
            return VRectF.m6344constructorimpl(VPointF.m6276getXimpl(j) - (VPointF.m6276getXimpl(j2) / 2.0f), VPointF.m6277getYimpl(j) - (VPointF.m6277getYimpl(j2) / 2.0f), (VPointF.m6276getXimpl(j2) / 2.0f) + VPointF.m6276getXimpl(j), (VPointF.m6277getYimpl(j2) / 2.0f) + VPointF.m6277getYimpl(j));
        }

        /* renamed from: fromLong-qMwHgNY, reason: not valid java name */
        public final long m6369fromLongqMwHgNY(long j) {
            return VRectF.m6345constructorimpl(j);
        }

        /* renamed from: fromTopLeft-xhIAdCI, reason: not valid java name */
        public final long m6370fromTopLeftxhIAdCI(long j, long j2) {
            return VRectF.m6344constructorimpl(VPointF.m6276getXimpl(j), VPointF.m6277getYimpl(j), VPointF.m6276getXimpl(j2) + VPointF.m6276getXimpl(j), VPointF.m6277getYimpl(j2) + VPointF.m6277getYimpl(j));
        }

        /* renamed from: getZERO-qtTiCRM, reason: not valid java name */
        public final long m6371getZEROqtTiCRM() {
            return VRectF.ZERO;
        }

        private Companion() {
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6347constructorimpl(RectF rectF) {
        return m6344constructorimpl(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6346constructorimpl(Rect rect) {
        return m6344constructorimpl(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6348constructorimpl(androidx.compose.ui.geometry.Rect rect) {
        return m6344constructorimpl(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6345constructorimpl(long j) {
        return j;
    }
}
