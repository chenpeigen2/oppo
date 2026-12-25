package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.DpKt;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda3 implements Function4 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;
    public /* synthetic */ SliderColors f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        SliderState sliderState = this.f$0;
        VolumeSliderDimensions volumeSliderDimensions = this.f$1;
        SliderColors sliderColors = this.f$2;
        androidx.compose.material3.SliderState sliderState2 = (androidx.compose.material3.SliderState) obj;
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if ((iIntValue & 6) == 0) {
            i = ((iIntValue & 8) == 0 ? composer.changed(sliderState2) : composer.changedInstance(sliderState2) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= composer.changed(mutableInteractionSource) ? 32 : 16;
        }
        if (composer.shouldExecute((i & 147) != 146, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(438767411, i, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:169)");
            }
            SliderDefaults.INSTANCE.m1615ThumbHwbPF3A(mutableInteractionSource, sliderState2, null, sliderColors, sliderState.isEnabled(), DpKt.m4523DpSizeYgX7TsA(volumeSliderDimensions.m6957getThumbWidthD9Ej5fM(), volumeSliderDimensions.m6956getThumbHeightD9Ej5fM()), composer, ((i >> 3) & 14) | 1572928 | ((i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
