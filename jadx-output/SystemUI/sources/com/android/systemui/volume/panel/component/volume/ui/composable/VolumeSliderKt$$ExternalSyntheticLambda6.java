package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.dialog.sliders.ui.compose.Contents;
import com.android.systemui.volume.dialog.sliders.ui.compose.TrackMeasurePolicy;
import com.android.systemui.volume.ui.compose.slider.SliderIconKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda6 implements Function4 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Icon.Loaded f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.$r8$classId) {
            case 0:
                Icon.Loaded loaded = this.f$0;
                VolumeSliderDimensions volumeSliderDimensions = this.f$1;
                TrackMeasurePolicy trackMeasurePolicy = (TrackMeasurePolicy) obj2;
                Composer composer = (Composer) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? composer.changed(trackMeasurePolicy) : composer.changedInstance(trackMeasurePolicy) ? 32 : 16;
                }
                if (composer.shouldExecute((iIntValue & 145) != 144, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1188391392, iIntValue, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:128)");
                    }
                    VolumeSliderKt$$ExternalSyntheticLambda9 volumeSliderKt$$ExternalSyntheticLambda9 = new VolumeSliderKt$$ExternalSyntheticLambda9(0);
                    volumeSliderKt$$ExternalSyntheticLambda9.f$0 = loaded;
                    volumeSliderKt$$ExternalSyntheticLambda9.f$1 = volumeSliderDimensions;
                    VarHandle.storeStoreFence();
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2129365442, true, volumeSliderKt$$ExternalSyntheticLambda9, composer, 54);
                    trackMeasurePolicy.isVisible(Contents.Inactive.TrackEndIcon.INSTANCE).getClass();
                    SliderIconKt.SliderIcon(composableLambdaRememberComposableLambda, !r0.booleanValue(), null, composer, 6, 4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Icon.Loaded loaded2 = this.f$0;
                VolumeSliderDimensions volumeSliderDimensions2 = this.f$1;
                TrackMeasurePolicy trackMeasurePolicy2 = (TrackMeasurePolicy) obj2;
                Composer composer2 = (Composer) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= (iIntValue2 & 64) == 0 ? composer2.changed(trackMeasurePolicy2) : composer2.changedInstance(trackMeasurePolicy2) ? 32 : 16;
                }
                if (composer2.shouldExecute((iIntValue2 & 145) != 144, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-677490268, iIntValue2, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:148)");
                    }
                    VolumeSliderKt$$ExternalSyntheticLambda9 volumeSliderKt$$ExternalSyntheticLambda92 = new VolumeSliderKt$$ExternalSyntheticLambda9(1);
                    volumeSliderKt$$ExternalSyntheticLambda92.f$0 = loaded2;
                    volumeSliderKt$$ExternalSyntheticLambda92.f$1 = volumeSliderDimensions2;
                    VarHandle.storeStoreFence();
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1655439622, true, volumeSliderKt$$ExternalSyntheticLambda92, composer2, 54);
                    Boolean boolIsVisible = trackMeasurePolicy2.isVisible(Contents.Inactive.TrackEndIcon.INSTANCE);
                    boolIsVisible.getClass();
                    SliderIconKt.SliderIcon(composableLambdaRememberComposableLambda2, boolIsVisible.booleanValue(), null, composer2, 6, 4);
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
