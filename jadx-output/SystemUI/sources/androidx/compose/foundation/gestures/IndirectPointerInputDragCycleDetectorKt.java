package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.IndirectPointerEventPrimaryDirectionalMotionAxis;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IndirectPointerInputDragCycleDetectorKt {
    /* renamed from: access$addIndirectPointerInputChange-Qf4Zb88, reason: not valid java name */
    public static final void m301access$addIndirectPointerInputChangeQf4Zb88(VelocityTracker velocityTracker, IndirectPointerInputChange indirectPointerInputChange, Orientation orientation, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis, IndirectPointerInputEventSmoother indirectPointerInputEventSmoother, long j) {
        float fIntBitsToFloat;
        int i = indirectPointerEventPrimaryDirectionalMotionAxis.value;
        long jM304smoothEventPositiontuRUvjQ = indirectPointerInputEventSmoother.m304smoothEventPositiontuRUvjQ(indirectPointerInputChange);
        if (orientation != null) {
            IndirectPointerEventPrimaryDirectionalMotionAxis.Companion companion = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion;
            if (i == companion.m3389getXnZO2Niw()) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jM304smoothEventPositiontuRUvjQ >> 32));
            } else if (i == companion.m3390getYnZO2Niw()) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jM304smoothEventPositiontuRUvjQ & 4294967295L));
            }
            if (orientation == Orientation.Horizontal) {
                jM304smoothEventPositiontuRUvjQ = (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            } else {
                jM304smoothEventPositiontuRUvjQ = (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L);
            }
        }
        velocityTracker.m3809addPositionUv8p0NA(indirectPointerInputChange.getUptimeMillis(), Offset.m2835plusMKHz9U(jM304smoothEventPositiontuRUvjQ, j));
    }

    public static final boolean access$changedToUpIgnoreConsumed(IndirectPointerInputChange indirectPointerInputChange) {
        return indirectPointerInputChange.getPreviousPressed() && !indirectPointerInputChange.getPressed();
    }

    public static final boolean changedToDownIgnoreConsumed(IndirectPointerInputChange indirectPointerInputChange) {
        return !indirectPointerInputChange.getPreviousPressed() && indirectPointerInputChange.getPressed();
    }

    /* renamed from: positionChangeInternal-wfG_k4k, reason: not valid java name */
    public static final long m302positionChangeInternalwfG_k4k(IndirectPointerInputChange indirectPointerInputChange, Orientation orientation, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis, boolean z) {
        long jM3398getPreviousPositionF1C5BW0;
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        int i = indirectPointerEventPrimaryDirectionalMotionAxis.value;
        if (orientation == null) {
            jM3398getPreviousPositionF1C5BW0 = indirectPointerInputChange.m3398getPreviousPositionF1C5BW0();
        } else {
            IndirectPointerEventPrimaryDirectionalMotionAxis.Companion companion = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion;
            if (i == companion.m3389getXnZO2Niw()) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.m3398getPreviousPositionF1C5BW0() >> 32));
            } else if (i == companion.m3390getYnZO2Niw()) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.m3398getPreviousPositionF1C5BW0() & 4294967295L));
            } else {
                jM3398getPreviousPositionF1C5BW0 = indirectPointerInputChange.m3398getPreviousPositionF1C5BW0();
            }
            if (orientation == Orientation.Horizontal) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j = jFloatToRawIntBits3 << 32;
            }
            jM3398getPreviousPositionF1C5BW0 = j | (jFloatToRawIntBits & 4294967295L);
        }
        return (z || !indirectPointerInputChange.isConsumed) ? Offset.m2834minusMKHz9U(m303primaryAxisPosition_bfSUIo(indirectPointerInputChange, orientation, indirectPointerEventPrimaryDirectionalMotionAxis), jM3398getPreviousPositionF1C5BW0) : Offset.Companion.m2843getZeroF1C5BW0();
    }

    /* renamed from: primaryAxisPosition-_bfSUIo, reason: not valid java name */
    public static final long m303primaryAxisPosition_bfSUIo(IndirectPointerInputChange indirectPointerInputChange, Orientation orientation, IndirectPointerEventPrimaryDirectionalMotionAxis indirectPointerEventPrimaryDirectionalMotionAxis) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        int i = indirectPointerEventPrimaryDirectionalMotionAxis.value;
        if (orientation == null) {
            return indirectPointerInputChange.m3397getPositionF1C5BW0();
        }
        IndirectPointerEventPrimaryDirectionalMotionAxis.Companion companion = IndirectPointerEventPrimaryDirectionalMotionAxis.Companion;
        if (i == companion.m3389getXnZO2Niw()) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.m3397getPositionF1C5BW0() >> 32));
        } else {
            if (i != companion.m3390getYnZO2Niw()) {
                return indirectPointerInputChange.m3397getPositionF1C5BW0();
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (indirectPointerInputChange.m3397getPositionF1C5BW0() & 4294967295L));
        }
        if (orientation == Orientation.Horizontal) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (jFloatToRawIntBits & 4294967295L);
    }
}
