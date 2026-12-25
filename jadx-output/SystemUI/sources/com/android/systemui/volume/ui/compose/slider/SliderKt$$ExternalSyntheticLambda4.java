package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda4 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function4 f$0;
    public /* synthetic */ MutableInteractionSource f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Function4 function4 = this.f$0;
                MutableInteractionSource mutableInteractionSource = this.f$1;
                SliderState sliderState = (SliderState) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-26119031, iIntValue, -1, "com.android.systemui.volume.ui.compose.slider.Slider.<anonymous> (Slider.kt:253)");
                    }
                    function4.invoke(sliderState, mutableInteractionSource, composer, Integer.valueOf((iIntValue & 14) | 8));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Function4 function42 = this.f$0;
                MutableInteractionSource mutableInteractionSource2 = this.f$1;
                SliderState sliderState2 = (SliderState) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? composer2.changed(sliderState2) : composer2.changedInstance(sliderState2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(657217751, iIntValue2, -1, "com.android.systemui.volume.ui.compose.slider.Slider.<anonymous> (Slider.kt:263)");
                    }
                    function42.invoke(sliderState2, mutableInteractionSource2, composer2, Integer.valueOf((iIntValue2 & 14) | 8));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
