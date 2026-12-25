package androidx.compose.material3;

import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda27 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RangeSliderState f$0;

    public /* synthetic */ SliderKt$$ExternalSyntheticLambda27(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        RangeSliderState rangeSliderState = this.f$0;
        switch (i) {
            case 0:
                IntSize intSize = (IntSize) obj;
                rangeSliderState.setStartThumbWidth$material3((int) (intSize.packedValue >> 32));
                rangeSliderState.setStartThumbHeight$material3((int) (intSize.packedValue & 4294967295L));
                break;
            case 1:
                SliderRange sliderRange = (SliderRange) obj;
                if (rangeSliderState.getOnValueChange$material3() != null) {
                    Function1 onValueChange$material3 = rangeSliderState.getOnValueChange$material3();
                    onValueChange$material3.getClass();
                    onValueChange$material3.invoke(sliderRange);
                } else {
                    rangeSliderState.setActiveRangeStart(SliderRange.m1629getStartimpl(sliderRange.packedValue));
                }
                break;
            case 2:
                IntSize intSize2 = (IntSize) obj;
                rangeSliderState.setEndThumbWidth$material3((int) (intSize2.packedValue >> 32));
                rangeSliderState.setEndThumbHeight$material3((int) (intSize2.packedValue & 4294967295L));
                break;
            default:
                SliderRange sliderRange2 = (SliderRange) obj;
                if (rangeSliderState.getOnValueChange$material3() != null) {
                    Function1 onValueChange$material32 = rangeSliderState.getOnValueChange$material3();
                    onValueChange$material32.getClass();
                    onValueChange$material32.invoke(sliderRange2);
                } else {
                    rangeSliderState.setActiveRangeEnd(SliderRange.m1628getEndInclusiveimpl(sliderRange2.packedValue));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
