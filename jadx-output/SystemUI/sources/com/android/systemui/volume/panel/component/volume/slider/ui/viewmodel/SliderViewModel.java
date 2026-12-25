package com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel;

import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SliderViewModel {
    StateFlow getSlider();

    SliderHapticsViewModel.Factory getSliderHapticsViewModelFactory();

    void onValueChangeFinished();

    void onValueChanged(SliderState sliderState, float f);

    void toggleMuted(SliderState sliderState);
}
