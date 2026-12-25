package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.volume.dialog.sliders.ui.compose.VolumeDialogSliderTrackKt;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ VolumeDialogSliderStateModel f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;
    public /* synthetic */ SliderColors f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$0;
        VolumeSliderDimensions volumeSliderDimensions = this.f$1;
        SliderColors sliderColors = this.f$2;
        SliderState sliderState = (SliderState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1826098348, iIntValue, -1, "com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlider.<anonymous> (VolumeDialogSliderViewBinder.kt:167)");
            }
            boolean z = !volumeDialogSliderStateModel.isDisabled;
            float fM6925getTrackSizeD9Ej5fM = volumeSliderDimensions.m6925getTrackSizeD9Ej5fM();
            VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6 volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6 = new VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6(0);
            volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6.f$0 = volumeDialogSliderStateModel;
            volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6.f$1 = volumeSliderDimensions;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1919379995, true, volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6, composer, 54);
            VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6 volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62 = new VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6(1);
            volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62.f$0 = volumeDialogSliderStateModel;
            volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62.f$1 = volumeSliderDimensions;
            VarHandle.storeStoreFence();
            VolumeDialogSliderTrackKt.m6926SliderTrackq58E_xs(sliderState, z, null, sliderColors, 0.0f, 0.0f, 0.0f, fM6925getTrackSizeD9Ej5fM, true, null, composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(-1023148825, true, volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62, composer, 54), composer, 8 | (iIntValue & 14), 390, 2676);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
