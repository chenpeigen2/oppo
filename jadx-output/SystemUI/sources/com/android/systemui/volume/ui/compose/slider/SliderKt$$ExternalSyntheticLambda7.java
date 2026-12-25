package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ AccessibilityParams f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ ClosedFloatingPointRange f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AccessibilityParams accessibilityParams = this.f$0;
        boolean z = this.f$1;
        float f = this.f$2;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$3;
        float f2 = this.f$4;
        Function1 function1 = this.f$5;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, accessibilityParams.getContentDescription());
        if (z) {
            String stateDescription = accessibilityParams.getStateDescription();
            if (stateDescription != null) {
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, stateDescription);
            }
            SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new ProgressBarRangeInfo(f, closedFloatingPointRange, 0));
        } else {
            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
        }
        SliderKt$$ExternalSyntheticLambda9 sliderKt$$ExternalSyntheticLambda9 = new SliderKt$$ExternalSyntheticLambda9();
        sliderKt$$ExternalSyntheticLambda9.f$0 = f;
        sliderKt$$ExternalSyntheticLambda9.f$1 = f2;
        sliderKt$$ExternalSyntheticLambda9.f$2 = closedFloatingPointRange;
        sliderKt$$ExternalSyntheticLambda9.f$3 = function1;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setProgress(semanticsPropertyReceiver, null, sliderKt$$ExternalSyntheticLambda9);
        return Unit.INSTANCE;
    }
}
