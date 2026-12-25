package androidx.compose.material3;

import androidx.compose.material3.SliderRange;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda41 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ RangeSliderState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int startSteps$material3;
        int endSteps$material3;
        boolean z = true;
        switch (this.$r8$classId) {
            case 0:
                ClosedFloatingPointRange closedFloatingPointRange = (ClosedFloatingPointRange) this.f$0;
                RangeSliderState rangeSliderState = this.f$1;
                float fCoerceIn = RangesKt___RangesKt.coerceIn(((Float) obj).floatValue(), ((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue());
                if (rangeSliderState.getStartSteps$material3() > 0 && (startSteps$material3 = rangeSliderState.getStartSteps$material3() + 1) >= 0) {
                    float fAbs = fCoerceIn;
                    float f = fAbs;
                    int i = 0;
                    while (true) {
                        float fLerp = MathHelpersKt.lerp(((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue(), i / (rangeSliderState.getStartSteps$material3() + 1));
                        float f2 = fLerp - fCoerceIn;
                        if (Math.abs(f2) <= fAbs) {
                            fAbs = Math.abs(f2);
                            f = fLerp;
                        }
                        if (i != startSteps$material3) {
                            i++;
                        } else {
                            fCoerceIn = f;
                        }
                    }
                }
                if (fCoerceIn == rangeSliderState.getActiveRangeStart()) {
                    z = false;
                } else {
                    long jSliderRange = SliderKt.SliderRange(fCoerceIn, rangeSliderState.getActiveRangeEnd());
                    long jSliderRange2 = SliderKt.SliderRange(rangeSliderState.getActiveRangeStart(), rangeSliderState.getActiveRangeEnd());
                    SliderRange.Companion companion = SliderRange.Companion;
                    if (jSliderRange != jSliderRange2) {
                        if (rangeSliderState.getOnValueChange$material3() != null) {
                            Function1 onValueChange$material3 = rangeSliderState.getOnValueChange$material3();
                            if (onValueChange$material3 != null) {
                                onValueChange$material3.invoke(SliderRange.m1627boximpl(jSliderRange));
                            }
                        } else {
                            rangeSliderState.setActiveRangeStart(SliderRange.m1629getStartimpl(jSliderRange));
                            rangeSliderState.setActiveRangeEnd(SliderRange.m1628getEndInclusiveimpl(jSliderRange));
                        }
                    }
                    Function0 onValueChangeFinished = rangeSliderState.getOnValueChangeFinished();
                    if (onValueChangeFinished != null) {
                        onValueChangeFinished.invoke();
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                ClosedFloatingPointRange closedFloatingPointRange2 = (ClosedFloatingPointRange) this.f$0;
                RangeSliderState rangeSliderState2 = this.f$1;
                float fCoerceIn2 = RangesKt___RangesKt.coerceIn(((Float) obj).floatValue(), ((Number) closedFloatingPointRange2.getStart()).floatValue(), ((Number) closedFloatingPointRange2.getEndInclusive()).floatValue());
                if (rangeSliderState2.getEndSteps$material3() > 0 && (endSteps$material3 = rangeSliderState2.getEndSteps$material3() + 1) >= 0) {
                    float fAbs2 = fCoerceIn2;
                    float f3 = fAbs2;
                    int i2 = 0;
                    while (true) {
                        float fLerp2 = MathHelpersKt.lerp(((Number) closedFloatingPointRange2.getStart()).floatValue(), ((Number) closedFloatingPointRange2.getEndInclusive()).floatValue(), i2 / (rangeSliderState2.getEndSteps$material3() + 1));
                        float f4 = fLerp2 - fCoerceIn2;
                        if (Math.abs(f4) <= fAbs2) {
                            fAbs2 = Math.abs(f4);
                            f3 = fLerp2;
                        }
                        if (i2 != endSteps$material3) {
                            i2++;
                        } else {
                            fCoerceIn2 = f3;
                        }
                    }
                }
                if (fCoerceIn2 == rangeSliderState2.getActiveRangeEnd()) {
                    z = false;
                } else {
                    long jSliderRange3 = SliderKt.SliderRange(rangeSliderState2.getActiveRangeStart(), fCoerceIn2);
                    long jSliderRange4 = SliderKt.SliderRange(rangeSliderState2.getActiveRangeStart(), rangeSliderState2.getActiveRangeEnd());
                    SliderRange.Companion companion2 = SliderRange.Companion;
                    if (jSliderRange3 != jSliderRange4) {
                        if (rangeSliderState2.getOnValueChange$material3() != null) {
                            Function1 onValueChange$material32 = rangeSliderState2.getOnValueChange$material3();
                            if (onValueChange$material32 != null) {
                                onValueChange$material32.invoke(SliderRange.m1627boximpl(jSliderRange3));
                            }
                        } else {
                            rangeSliderState2.setActiveRangeStart(SliderRange.m1629getStartimpl(jSliderRange3));
                            rangeSliderState2.setActiveRangeEnd(SliderRange.m1628getEndInclusiveimpl(jSliderRange3));
                        }
                    }
                    Function0 onValueChangeFinished2 = rangeSliderState2.getOnValueChangeFinished();
                    if (onValueChangeFinished2 != null) {
                        onValueChangeFinished2.invoke();
                    }
                }
                return Boolean.valueOf(z);
            default:
                RangeSliderState rangeSliderState3 = this.f$1;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f$0;
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (PointerEventKt.positionChange(pointerInputChange) >> 32));
                boolean z2 = ref$BooleanRef.element;
                if (rangeSliderState3.isRtl$material3()) {
                    fIntBitsToFloat = -fIntBitsToFloat;
                }
                rangeSliderState3.onDrag$material3(fIntBitsToFloat, z2);
                pointerInputChange.consume();
                return Unit.INSTANCE;
        }
    }
}
