package com.android.compose.gesture;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TouchSlopDetector {
    private Orientation orientation;
    public long totalPositionChange;

    public TouchSlopDetector(long j, Orientation orientation) {
        this.orientation = orientation;
        this.totalPositionChange = j;
    }

    /* renamed from: getPostSlopOffset-qto3Fdw$default, reason: not valid java name */
    public static long m4953getPostSlopOffsetqto3Fdw$default(TouchSlopDetector touchSlopDetector, long j, float f) {
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(touchSlopDetector.totalPositionChange, j);
        touchSlopDetector.totalPositionChange = jM2835plusMKHz9U;
        if ((touchSlopDetector.orientation == null ? Offset.m2832getDistanceimpl(jM2835plusMKHz9U) : Math.abs(touchSlopDetector.m4954mainAxisk4lQ0M(jM2835plusMKHz9U))) < f) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        Orientation orientation = touchSlopDetector.orientation;
        long j2 = touchSlopDetector.totalPositionChange;
        if (orientation == null) {
            return Offset.m2834minusMKHz9U(touchSlopDetector.totalPositionChange, Offset.m2836timestuRUvjQ(f, Offset.m2830divtuRUvjQ(Offset.m2832getDistanceimpl(j2), j2)));
        }
        float fM4954mainAxisk4lQ0M = touchSlopDetector.m4954mainAxisk4lQ0M(j2) - (Math.signum(touchSlopDetector.m4954mainAxisk4lQ0M(touchSlopDetector.totalPositionChange)) * f);
        long j3 = touchSlopDetector.totalPositionChange;
        Orientation orientation2 = touchSlopDetector.orientation;
        Orientation orientation3 = Orientation.Horizontal;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (orientation2 == orientation3 ? j3 & 4294967295L : j3 >> 32));
        if (touchSlopDetector.orientation == orientation3) {
            return (Float.floatToRawIntBits(fM4954mainAxisk4lQ0M) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
        }
        return (Float.floatToRawIntBits(fM4954mainAxisk4lQ0M) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    /* renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m4954mainAxisk4lQ0M(long j) {
        return Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j >> 32 : j & 4294967295L));
    }

    public final void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }
}
