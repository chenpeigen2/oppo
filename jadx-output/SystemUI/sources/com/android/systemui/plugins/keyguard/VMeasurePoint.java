package com.android.systemui.plugins.keyguard;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class VMeasurePoint {
    public static final Companion Companion = new Companion(null);
    private final long data;

    private /* synthetic */ VMeasurePoint(long j) {
        this.data = j;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ VMeasurePoint m6175boximpl(long j) {
        return new VMeasurePoint(j);
    }

    /* renamed from: component1-2DIzJS0, reason: not valid java name */
    public static final int m6176component12DIzJS0(long j) {
        return m6185getWidth2DIzJS0(j);
    }

    /* renamed from: component2-2DIzJS0, reason: not valid java name */
    public static final int m6177component22DIzJS0(long j) {
        return m6182getHeight2DIzJS0(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6178constructorimpl(int i, int i2) {
        return m6179constructorimpl(VPointKt.pack(i, i2));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m6180equalsimpl(long j, Object obj) {
        return (obj instanceof VMeasurePoint) && j == ((VMeasurePoint) obj).m6190unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6181equalsimpl0(long j, long j2) {
        return ULong.m10838equalsimpl0(j, j2);
    }

    /* renamed from: getHeight-2DIzJS0, reason: not valid java name */
    public static final int m6182getHeight2DIzJS0(long j) {
        return VMeasureSpec.m6194constructorimpl(VPointKt.m6316unpackYVKZWuLQ(j));
    }

    /* renamed from: getMode-fngGk2o, reason: not valid java name */
    public static final long m6183getModefngGk2o(long j) {
        return VPoint.m6213constructorimpl(VMeasureSpec.m6199getModeimpl(m6185getWidth2DIzJS0(j)).getValue(), VMeasureSpec.m6199getModeimpl(m6182getHeight2DIzJS0(j)).getValue());
    }

    /* renamed from: getSize-fngGk2o, reason: not valid java name */
    public static final long m6184getSizefngGk2o(long j) {
        return VPoint.m6213constructorimpl(VMeasureSpec.m6200getSizeimpl(m6185getWidth2DIzJS0(j)), VMeasureSpec.m6200getSizeimpl(m6182getHeight2DIzJS0(j)));
    }

    /* renamed from: getWidth-2DIzJS0, reason: not valid java name */
    public static final int m6185getWidth2DIzJS0(long j) {
        return VMeasureSpec.m6194constructorimpl(VPointKt.m6315unpackXVKZWuLQ(j));
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m6186hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m6187toLongimpl(long j) {
        return j;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m6188toStringimpl(long j) {
        return CarZone$$ExternalSyntheticOutline0.m("({", VMeasureSpec.m6202toStringimpl(m6185getWidth2DIzJS0(j)), "}, {", VMeasureSpec.m6202toStringimpl(m6182getHeight2DIzJS0(j)), "})");
    }

    public boolean equals(Object obj) {
        return m6180equalsimpl(this.data, obj);
    }

    /* renamed from: getData-s-VKNKU, reason: not valid java name */
    public final long m6189getDatasVKNKU() {
        return this.data;
    }

    public int hashCode() {
        return m6186hashCodeimpl(this.data);
    }

    public String toString() {
        return m6188toStringimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6190unboximpl() {
        return this.data;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: fromLong-L3gw2MY, reason: not valid java name */
        public final long m6191fromLongL3gw2MY(long j) {
            return VMeasurePoint.m6179constructorimpl(j);
        }

        /* renamed from: fromSpecs-3XjyQMs, reason: not valid java name */
        public final long m6192fromSpecs3XjyQMs(int i, int i2) {
            return VMeasurePoint.m6179constructorimpl(VPointKt.pack(i, i2));
        }

        private Companion() {
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m6179constructorimpl(long j) {
        return j;
    }
}
