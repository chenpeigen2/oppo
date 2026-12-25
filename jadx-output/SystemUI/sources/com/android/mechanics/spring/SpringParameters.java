package com.android.mechanics.spring;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SpringParameters {
    public static final Companion Companion = new Companion();
    public static final long Snap = SpringParametersKt.SpringParameters(100000.0f, 1.0f);
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getSnap-Xm82nJY, reason: not valid java name */
        public final long m5283getSnapXm82nJY() {
            return SpringParameters.Snap;
        }
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5279equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getDampingRatio-impl, reason: not valid java name */
    public static final float m5280getDampingRatioimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: getStiffness-impl, reason: not valid java name */
    public static final float m5281getStiffnessimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5282toStringimpl(long j) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("MechanicsSpringSpec(stiffness=", m5281getStiffnessimpl(j), ", dampingRatio=", m5280getDampingRatioimpl(j), ")");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SpringParameters) && this.packedValue == ((SpringParameters) obj).packedValue;
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m5282toStringimpl(this.packedValue);
    }
}
