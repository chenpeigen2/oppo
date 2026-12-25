package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.dialog.sliders.ui.compose.VolumeDialogSliderTrackKt;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;
    public /* synthetic */ SliderColors f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ComposableLambda composableLambda;
        SliderState sliderState = this.f$0;
        VolumeSliderDimensions volumeSliderDimensions = this.f$1;
        SliderColors sliderColors = this.f$2;
        androidx.compose.material3.SliderState sliderState2 = (androidx.compose.material3.SliderState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(sliderState2) : composer.changedInstance(sliderState2) ? 4 : 2;
        }
        int i = 0;
        int i2 = 1;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-93136599, iIntValue, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:120)");
            }
            int i3 = iIntValue;
            boolean zIsEnabled = sliderState.isEnabled();
            float fM6958getTrackHeightD9Ej5fM = volumeSliderDimensions.m6958getTrackHeightD9Ej5fM();
            Icon.Loaded icon = sliderState.getIcon();
            ComposableLambda composableLambdaRememberComposableLambda = null;
            if (icon == null) {
                composer.startReplaceGroup(-83133680);
                composer.endReplaceGroup();
                composableLambda = null;
            } else {
                composer.startReplaceGroup(-83133679);
                VolumeSliderKt$$ExternalSyntheticLambda6 volumeSliderKt$$ExternalSyntheticLambda6 = new VolumeSliderKt$$ExternalSyntheticLambda6(i);
                volumeSliderKt$$ExternalSyntheticLambda6.f$0 = icon;
                volumeSliderKt$$ExternalSyntheticLambda6.f$1 = volumeSliderDimensions;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1188391392, true, volumeSliderKt$$ExternalSyntheticLambda6, composer, 54);
                composer.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda2;
            }
            Icon.Loaded icon2 = sliderState.getIcon();
            if (icon2 == null) {
                composer.startReplaceGroup(-81918449);
            } else {
                composer.startReplaceGroup(-81918448);
                VolumeSliderKt$$ExternalSyntheticLambda6 volumeSliderKt$$ExternalSyntheticLambda62 = new VolumeSliderKt$$ExternalSyntheticLambda6(i2);
                volumeSliderKt$$ExternalSyntheticLambda62.f$0 = icon2;
                volumeSliderKt$$ExternalSyntheticLambda62.f$1 = volumeSliderDimensions;
                VarHandle.storeStoreFence();
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-677490268, true, volumeSliderKt$$ExternalSyntheticLambda62, composer, 54);
            }
            composer.endReplaceGroup();
            VolumeDialogSliderTrackKt.m6926SliderTrackq58E_xs(sliderState2, zIsEnabled, null, sliderColors, 0.0f, InternalDimensions.INSTANCE.m6953getSliderTrackRoundedCornerD9Ej5fM(), 0.0f, fM6958getTrackHeightD9Ej5fM, false, null, composableLambda, null, composableLambdaRememberComposableLambda, composer, 196616 | (i3 & 14), 0, 2900);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
