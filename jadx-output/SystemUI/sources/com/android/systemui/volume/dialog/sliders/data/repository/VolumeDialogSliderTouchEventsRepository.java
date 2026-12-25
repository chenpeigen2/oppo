package com.android.systemui.volume.dialog.sliders.data.repository;

import com.android.systemui.volume.dialog.sliders.shared.model.SliderInputEvent;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderTouchEventsRepository {
    private final MutableStateFlow mutableSliderTouchEvents;
    private final Flow sliderTouchEvent;

    public VolumeDialogSliderTouchEventsRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.mutableSliderTouchEvents = MutableStateFlow;
        this.sliderTouchEvent = FlowKt.filterNotNull(MutableStateFlow);
    }

    public final Flow getSliderTouchEvent() {
        return this.sliderTouchEvent;
    }

    public final void update(SliderInputEvent.Touch touch) {
        this.mutableSliderTouchEvents.setValue(touch);
    }
}
