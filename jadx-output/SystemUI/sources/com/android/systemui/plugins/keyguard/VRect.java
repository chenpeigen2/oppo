package com.android.systemui.plugins.keyguard;

import android.graphics.Rect;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VRect {
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m6318constructorimpl(0, 0, 0, 0);
    private final long data;

    private /* synthetic */ VRect(long j) {
        this.data = j;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VRect m6317boximpl(long j) {
        return new VRect(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6320constructorimpl(Rect rect) {
        return m6321constructorimpl((short) rect.left, (short) rect.top, (short) rect.right, (short) rect.bottom);
    }

    /* renamed from: contains-PjKhEfY, reason: not valid java name */
    public static final boolean m6322containsPjKhEfY(long j, long j2) {
        return m6328getLeftimpl(j) < VPoint.m6221getXimpl(j2) && VPoint.m6221getXimpl(j2) < m6329getRightimpl(j) && m6331getTopimpl(j) < VPoint.m6222getYimpl(j2) && VPoint.m6222getYimpl(j2) < m6325getBottomimpl(j);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6323equalsimpl(long j, Object obj) {
        return (obj instanceof VRect) && j == ((VRect) obj).m6338unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6324equalsimpl0(long j, long j2) {
        return ULong.m10838equalsimpl0(j, j2);
    }

    /* renamed from: getBottom-impl, reason: not valid java name */
    public static final int m6325getBottomimpl(long j) {
        return VRectKt.m6376unpackBottomVKZWuLQ(j);
    }

    /* renamed from: getCenter-fngGk2o, reason: not valid java name */
    public static final long m6326getCenterfngGk2o(long j) {
        return VPoint.m6230plusd2Ar6aY(VPoint.m6213constructorimpl(m6328getLeftimpl(j), m6331getTopimpl(j)), VPoint.m6215divHu75qyY(m6330getSizefngGk2o(j), 2));
    }

    /* renamed from: getHeight-impl, reason: not valid java name */
    public static final int m6327getHeightimpl(long j) {
        return m6325getBottomimpl(j) - m6331getTopimpl(j);
    }

    /* renamed from: getLeft-impl, reason: not valid java name */
    public static final int m6328getLeftimpl(long j) {
        return VRectKt.m6377unpackLeftVKZWuLQ(j);
    }

    /* renamed from: getRight-impl, reason: not valid java name */
    public static final int m6329getRightimpl(long j) {
        return VRectKt.m6378unpackRightVKZWuLQ(j);
    }

    /* renamed from: getSize-fngGk2o, reason: not valid java name */
    public static final long m6330getSizefngGk2o(long j) {
        return VPoint.m6213constructorimpl(m6332getWidthimpl(j), m6327getHeightimpl(j));
    }

    /* renamed from: getTop-impl, reason: not valid java name */
    public static final int m6331getTopimpl(long j) {
        return VRectKt.m6379unpackTopVKZWuLQ(j);
    }

    /* renamed from: getWidth-impl, reason: not valid java name */
    public static final int m6332getWidthimpl(long j) {
        return m6329getRightimpl(j) - m6328getLeftimpl(j);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6333hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m6334toLongimpl(long j) {
        return j;
    }

    /* renamed from: toRect-impl, reason: not valid java name */
    public static final Rect m6335toRectimpl(long j) {
        return new Rect(m6328getLeftimpl(j), m6331getTopimpl(j), m6329getRightimpl(j), m6325getBottomimpl(j));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m6336toStringimpl(long j) {
        return TimerSpan$$ExternalSyntheticOutline0.m(m6329getRightimpl(j), m6325getBottomimpl(j), ", ", ")", FloatList$$ExternalSyntheticOutline0.m("(", m6328getLeftimpl(j), m6331getTopimpl(j), ", ", ") -> ("));
    }

    public boolean equals(Object obj) {
        return m6323equalsimpl(this.data, obj);
    }

    /* renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m6337getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m6333hashCodeimpl(this.data);
    }

    public String toString() {
        return m6336toStringimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6338unboximpl() {
        return this.data;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: fromCenter-XIQ9OyY, reason: not valid java name */
        public final long m6339fromCenterXIQ9OyY(long j, long j2) {
            return VRect.m6321constructorimpl((short) (VPoint.m6221getXimpl(j) - (VPoint.m6221getXimpl(j2) / 2)), (short) (VPoint.m6222getYimpl(j) - (VPoint.m6222getYimpl(j2) / 2)), (short) ((VPoint.m6221getXimpl(j2) / 2) + VPoint.m6221getXimpl(j)), (short) ((VPoint.m6222getYimpl(j2) / 2) + VPoint.m6222getYimpl(j)));
        }

        /* renamed from: fromLong-O3xew5g, reason: not valid java name */
        public final long m6340fromLongO3xew5g(long j) {
            return VRect.m6319constructorimpl(j);
        }

        /* renamed from: fromTopLeft-XIQ9OyY, reason: not valid java name */
        public final long m6341fromTopLeftXIQ9OyY(long j, long j2) {
            return VRect.m6321constructorimpl((short) VPoint.m6221getXimpl(j), (short) VPoint.m6222getYimpl(j), (short) (VPoint.m6221getXimpl(j2) + VPoint.m6221getXimpl(j)), (short) (VPoint.m6222getYimpl(j2) + VPoint.m6222getYimpl(j)));
        }

        /* renamed from: getZERO-sYc-EPQ, reason: not valid java name */
        public final long m6342getZEROsYcEPQ() {
            return VRect.ZERO;
        }

        private Companion() {
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6319constructorimpl(long j) {
        return j;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6318constructorimpl(int i, int i2, int i3, int i4) {
        return m6321constructorimpl((short) i, (short) i2, (short) i3, (short) i4);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6321constructorimpl(short s, short s2, short s3, short s4) {
        return m6319constructorimpl(VRectKt.pack(s, s2, s3, s4));
    }
}
