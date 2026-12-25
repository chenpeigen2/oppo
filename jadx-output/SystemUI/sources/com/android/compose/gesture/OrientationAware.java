package com.android.compose.gesture;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface OrientationAware {
    Orientation getOrientation();

    /* renamed from: toFloat-TH1AsA0$1, reason: not valid java name */
    default float m4946toFloatTH1AsA0$1(long j) {
        int iOrdinal = getOrientation().ordinal();
        if (iOrdinal == 0) {
            return Velocity.m4603getYimpl(j);
        }
        if (iOrdinal == 1) {
            return Velocity.m4602getXimpl(j);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    /* renamed from: toFloat-k-4lQ0M$1, reason: not valid java name */
    default float m4947toFloatk4lQ0M$1(long j) {
        int iOrdinal = getOrientation().ordinal();
        if (iOrdinal == 0) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        if (iOrdinal == 1) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    /* renamed from: toOffset-tuRUvjQ$1, reason: not valid java name */
    default long m4948toOffsettuRUvjQ$1(float f) {
        int iOrdinal = getOrientation().ordinal();
        if (iOrdinal == 0) {
            return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
        }
        if (iOrdinal == 1) {
            return (Float.floatToRawIntBits(f) << 32) | (4294967295L & Float.floatToRawIntBits(0.0f));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* renamed from: toVelocity-adjELrA$1, reason: not valid java name */
    default long m4949toVelocityadjELrA$1(float f) {
        int iOrdinal = getOrientation().ordinal();
        if (iOrdinal == 0) {
            return VelocityKt.Velocity(0.0f, f);
        }
        if (iOrdinal == 1) {
            return VelocityKt.Velocity(f, 0.0f);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }
}
