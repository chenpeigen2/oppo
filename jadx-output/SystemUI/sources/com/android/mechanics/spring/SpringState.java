package com.android.mechanics.spring;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SpringState {
    public static final Companion Companion = new Companion();
    public static final long AtRest = SpringStateKt.SpringState(0.0f, 0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAtRest-cKNkDq8, reason: not valid java name */
        public final long m5288getAtRestcKNkDq8() {
            return SpringState.AtRest;
        }
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5284equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* renamed from: getDisplacement-impl, reason: not valid java name */
    public static final float m5285getDisplacementimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: getVelocity-impl, reason: not valid java name */
    public static final float m5286getVelocityimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5287toStringimpl(long j) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m("MechanicsSpringState(displacement=", m5285getDisplacementimpl(j), ", velocity=", m5286getVelocityimpl(j), ")");
    }
}
