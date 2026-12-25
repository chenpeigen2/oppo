package androidx.compose.material3;

import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda35 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderState f$0;

    public /* synthetic */ SliderKt$$ExternalSyntheticLambda35(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int steps;
        int i = this.$r8$classId;
        SliderState sliderState = this.f$0;
        switch (i) {
            case 0:
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                if (sliderState.getOnValueChange() != null) {
                    Function1 onValueChange = sliderState.getOnValueChange();
                    onValueChange.getClass();
                    onValueChange.invoke(f);
                } else {
                    sliderState.setValue(fFloatValue);
                }
                return Unit.INSTANCE;
            case 1:
                IntSize intSize = (IntSize) obj;
                sliderState.setThumbWidth$material3((int) (intSize.packedValue >> 32));
                sliderState.setThumbHeight$material3((int) (intSize.packedValue & 4294967295L));
                return Unit.INSTANCE;
            case 2:
                float fCoerceIn = RangesKt___RangesKt.coerceIn(((Float) obj).floatValue(), ((Number) sliderState.getValueRange().getStart()).floatValue(), ((Number) sliderState.getValueRange().getEndInclusive()).floatValue());
                boolean z = false;
                if (sliderState.getSteps() > 0 && (steps = sliderState.getSteps() + 1) >= 0) {
                    float fAbs = fCoerceIn;
                    float f2 = fAbs;
                    int i2 = 0;
                    while (true) {
                        float fLerp = MathHelpersKt.lerp(((Number) sliderState.getValueRange().getStart()).floatValue(), ((Number) sliderState.getValueRange().getEndInclusive()).floatValue(), i2 / (sliderState.getSteps() + 1));
                        float f3 = fLerp - fCoerceIn;
                        if (Math.abs(f3) <= fAbs) {
                            fAbs = Math.abs(f3);
                            f2 = fLerp;
                        }
                        if (i2 != steps) {
                            i2++;
                        } else {
                            fCoerceIn = f2;
                        }
                    }
                }
                if (fCoerceIn != sliderState.getValue()) {
                    if (fCoerceIn != sliderState.getValue()) {
                        if (sliderState.getOnValueChange() != null) {
                            Function1 onValueChange2 = sliderState.getOnValueChange();
                            if (onValueChange2 != null) {
                                onValueChange2.invoke(Float.valueOf(fCoerceIn));
                            }
                        } else {
                            sliderState.setValue(fCoerceIn);
                        }
                    }
                    Function0 onValueChangeFinished = sliderState.getOnValueChangeFinished();
                    if (onValueChangeFinished != null) {
                        onValueChangeFinished.invoke();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                sliderState.dispatchRawDelta(0.0f);
                sliderState.getGestureEndAction$material3().invoke();
                return Unit.INSTANCE;
        }
    }
}
