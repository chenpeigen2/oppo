package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TouchSlopDetector {
    private Orientation orientation;
    public long totalPositionChange;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                Orientation orientation = Orientation.Vertical;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Orientation orientation2 = Orientation.Vertical;
                iArr[0] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TouchSlopDetector(Orientation orientation, int i) {
        this(Offset.Companion.m2843getZeroF1C5BW0(), (i & 1) != 0 ? null : orientation);
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    /* renamed from: getPostSlopOffset-qto3Fdw, reason: not valid java name */
    public final long m330getPostSlopOffsetqto3Fdw(long j, float f, boolean z) {
        long jM2835plusMKHz9U;
        long j2 = this.totalPositionChange;
        if (z) {
            jM2835plusMKHz9U = Offset.m2835plusMKHz9U(j2, j);
            this.totalPositionChange = jM2835plusMKHz9U;
        } else {
            jM2835plusMKHz9U = Offset.m2835plusMKHz9U(j2, j);
        }
        if ((this.orientation == null ? Offset.m2832getDistanceimpl(jM2835plusMKHz9U) : Math.abs(m332mainAxisk4lQ0M(jM2835plusMKHz9U))) < f) {
            return Offset.Companion.m2842getUnspecifiedF1C5BW0();
        }
        Orientation orientation = this.orientation;
        long j3 = this.totalPositionChange;
        if (orientation == null) {
            return Offset.m2834minusMKHz9U(this.totalPositionChange, Offset.m2836timestuRUvjQ(f, Offset.m2830divtuRUvjQ(Offset.m2832getDistanceimpl(j3), j3)));
        }
        float fM332mainAxisk4lQ0M = m332mainAxisk4lQ0M(j3) - (Math.signum(m332mainAxisk4lQ0M(this.totalPositionChange)) * f);
        long j4 = this.totalPositionChange;
        Orientation orientation2 = this.orientation;
        Orientation orientation3 = Orientation.Horizontal;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (orientation2 == orientation3 ? j4 & 4294967295L : j4 >> 32));
        if (this.orientation == orientation3) {
            return (Float.floatToRawIntBits(fM332mainAxisk4lQ0M) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
        }
        return (Float.floatToRawIntBits(fM332mainAxisk4lQ0M) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* renamed from: isDeltaAtAngleOfInterest-k-4lQ0M, reason: not valid java name */
    public final boolean m331isDeltaAtAngleOfInterestk4lQ0M(long j) {
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(this.totalPositionChange, j);
        double dAtan2 = (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jM2835plusMKHz9U & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jM2835plusMKHz9U >> 32))))) * 180.0f) / 3.141592653589793d;
        Orientation orientation = this.orientation;
        int i = orientation == null ? -1 : WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        return i != 1 ? i == 2 && dAtan2 > 30.0d : dAtan2 < 30.0d;
    }

    /* renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m332mainAxisk4lQ0M(long j) {
        return Float.intBitsToFloat((int) (this.orientation == Orientation.Horizontal ? j >> 32 : j & 4294967295L));
    }

    public final void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public TouchSlopDetector(long j, Orientation orientation) {
        this.orientation = orientation;
        this.totalPositionChange = j;
    }
}
