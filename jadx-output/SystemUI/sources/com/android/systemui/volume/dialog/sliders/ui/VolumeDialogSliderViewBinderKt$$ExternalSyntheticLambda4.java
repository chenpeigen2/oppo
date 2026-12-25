package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.DpKt;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda4 implements Function4 {
    public /* synthetic */ VolumeDialogSliderStateModel f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;
    public /* synthetic */ SliderColors f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$0;
        VolumeSliderDimensions volumeSliderDimensions = this.f$1;
        SliderColors sliderColors = this.f$2;
        SliderState sliderState = (SliderState) obj;
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if ((iIntValue & 6) == 0) {
            i = ((iIntValue & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= composer.changed(mutableInteractionSource) ? 32 : 16;
        }
        if (composer.shouldExecute((i & 147) != 146, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1793235170, i, -1, "com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlider.<anonymous> (VolumeDialogSliderViewBinder.kt:200)");
            }
            SliderDefaults.INSTANCE.m1615ThumbHwbPF3A(mutableInteractionSource, sliderState, null, sliderColors, !volumeDialogSliderStateModel.isDisabled, DpKt.m4523DpSizeYgX7TsA(volumeSliderDimensions.m6924getThumbWidthD9Ej5fM(), volumeSliderDimensions.m6923getThumbHeightD9Ej5fM()), composer, ((i >> 3) & 14) | 1572928 | ((i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
