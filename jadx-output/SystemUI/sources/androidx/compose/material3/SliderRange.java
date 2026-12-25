package androidx.compose.material3;

import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderRange {
    public static final Companion Companion = new Companion();
    public static final long Unspecified = SliderKt.SliderRange(Float.NaN, Float.NaN);
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getUnspecified-FYbKRX4$annotations, reason: not valid java name */
        public static /* synthetic */ void m1631getUnspecifiedFYbKRX4$annotations() {
        }

        /* renamed from: getUnspecified-FYbKRX4, reason: not valid java name */
        public final long m1632getUnspecifiedFYbKRX4() {
            return SliderRange.Unspecified;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ SliderRange m1627boximpl(long j) {
        SliderRange sliderRange = new SliderRange();
        sliderRange.packedValue = j;
        VarHandle.storeStoreFence();
        return sliderRange;
    }

    public static /* synthetic */ void getEndInclusive$annotations() {
    }

    /* renamed from: getEndInclusive-impl, reason: not valid java name */
    public static final float m1628getEndInclusiveimpl(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("SliderRange is unspecified");
        return 0.0f;
    }

    public static /* synthetic */ void getStart$annotations() {
    }

    /* renamed from: getStart-impl, reason: not valid java name */
    public static final float m1629getStartimpl(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("SliderRange is unspecified");
        return 0.0f;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1630toStringimpl(long j) {
        float f = SliderKt.TrackHeight;
        if (j == Companion.m1632getUnspecifiedFYbKRX4()) {
            return "FloatRange.Unspecified";
        }
        return m1629getStartimpl(j) + ".." + m1628getEndInclusiveimpl(j);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SliderRange) && this.packedValue == ((SliderRange) obj).packedValue;
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m1630toStringimpl(this.packedValue);
    }
}
