package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda39 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ RangeSliderState f$1;
    public /* synthetic */ ClosedFloatingPointRange f$2;

    public /* synthetic */ SliderKt$$ExternalSyntheticLambda39(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                RangeSliderState rangeSliderState = this.f$1;
                ClosedFloatingPointRange closedFloatingPointRange = this.f$2;
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                if (!z) {
                    SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
                }
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, String.valueOf(MathKt.roundToInt(rangeSliderState.getActiveRangeEnd() * 100.0f) / 100.0f));
                SliderKt$$ExternalSyntheticLambda41 sliderKt$$ExternalSyntheticLambda41 = new SliderKt$$ExternalSyntheticLambda41(1);
                sliderKt$$ExternalSyntheticLambda41.f$0 = closedFloatingPointRange;
                sliderKt$$ExternalSyntheticLambda41.f$1 = rangeSliderState;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setProgress(semanticsPropertyReceiver, null, sliderKt$$ExternalSyntheticLambda41);
                break;
            default:
                boolean z2 = this.f$0;
                RangeSliderState rangeSliderState2 = this.f$1;
                ClosedFloatingPointRange closedFloatingPointRange2 = this.f$2;
                SemanticsPropertyReceiver semanticsPropertyReceiver2 = (SemanticsPropertyReceiver) obj;
                if (!z2) {
                    SemanticsPropertiesKt.disabled(semanticsPropertyReceiver2);
                }
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver2, String.valueOf(MathKt.roundToInt(rangeSliderState2.getActiveRangeStart() * 100.0f) / 100.0f));
                SliderKt$$ExternalSyntheticLambda41 sliderKt$$ExternalSyntheticLambda412 = new SliderKt$$ExternalSyntheticLambda41(0);
                sliderKt$$ExternalSyntheticLambda412.f$0 = closedFloatingPointRange2;
                sliderKt$$ExternalSyntheticLambda412.f$1 = rangeSliderState2;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.setProgress(semanticsPropertyReceiver2, null, sliderKt$$ExternalSyntheticLambda412);
                break;
        }
        return Unit.INSTANCE;
    }
}
