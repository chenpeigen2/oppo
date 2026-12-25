package com.android.systemui.volume.dialog.sliders.ui;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.R;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderViewBinder {
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final SliderHapticsViewModel.Factory hapticsViewModelFactory;
    private final VolumeDialogOverscrollViewModel overscrollViewModel;
    private final VolumeDialogSliderViewModel viewModel;

    /* renamed from: $r8$lambda$zD5ed_Wrpl3PPk2SVQOdX-_fV70, reason: not valid java name */
    public static Unit m6920$r8$lambda$zD5ed_Wrpl3PPk2SVQOdX_fV70(VolumeDialogSliderViewBinder volumeDialogSliderViewBinder, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1060546873, i, -1, "com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSliderViewBinder.bind.<anonymous>.<anonymous> (VolumeDialogSliderViewBinder.kt:79)");
            }
            VolumeDialogSliderViewBinderKt.VolumeDialogSlider(volumeDialogSliderViewBinder.viewModel, volumeDialogSliderViewBinder.overscrollViewModel, volumeDialogSliderViewBinder.hapticsViewModelFactory, null, null, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public VolumeDialogSliderViewBinder(VolumeDialogSliderViewModel volumeDialogSliderViewModel, VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel, SliderHapticsViewModel.Factory factory, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.viewModel = volumeDialogSliderViewModel;
        this.overscrollViewModel = volumeDialogOverscrollViewModel;
        this.hapticsViewModelFactory = factory;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
    }

    public final void bind(View view) {
        this.expandedAudioTileDetailsFeatureInteractor.getClass();
        ComposeView composeView = (ComposeView) view.requireViewById(R.id.volume_dialog_slider);
        VolumeDialogSliderViewBinder$$ExternalSyntheticLambda0 volumeDialogSliderViewBinder$$ExternalSyntheticLambda0 = new VolumeDialogSliderViewBinder$$ExternalSyntheticLambda0(0);
        volumeDialogSliderViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-509173949, true, volumeDialogSliderViewBinder$$ExternalSyntheticLambda0));
    }
}
