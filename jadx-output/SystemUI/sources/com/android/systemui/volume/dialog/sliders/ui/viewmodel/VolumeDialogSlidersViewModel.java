package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.dialog.shared.VolumeDialogLogger;
import com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSlidersViewModel {
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final VolumeDialogSliderComponent.Factory sliderComponentFactory;
    private final Flow sliders;
    private final VolumeDialogLogger volumeDialogLogger;

    public VolumeDialogSlidersViewModel(CoroutineScope coroutineScope, VolumeDialogSlidersInteractor volumeDialogSlidersInteractor, VolumeDialogSliderComponent.Factory factory, VolumeDialogLogger volumeDialogLogger, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.sliderComponentFactory = factory;
        this.volumeDialogLogger = volumeDialogLogger;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
        expandedAudioTileDetailsFeatureInteractor.getClass();
        Flow sliders = volumeDialogSlidersInteractor.getSliders();
        VolumeDialogSlidersViewModel$special$$inlined$map$1 volumeDialogSlidersViewModel$special$$inlined$map$1 = new VolumeDialogSlidersViewModel$special$$inlined$map$1();
        volumeDialogSlidersViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = sliders;
        volumeDialogSlidersViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sliders = FlowKt.filterNotNull(FlowKt.stateIn(volumeDialogSlidersViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), null));
    }

    public final boolean getShowBlur() {
        return false;
    }

    public final Flow getSliders() {
        return this.sliders;
    }
}
