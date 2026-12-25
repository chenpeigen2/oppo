package com.android.systemui.haptics.slider;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderStateProducer implements SliderEventProducer {
    private final MutableStateFlow _currentEvent = StateFlowKt.MutableStateFlow(new SliderEvent(SliderEventType.NOTHING, 0.0f));

    public final void onProgressChanged(float f, boolean z) {
        this._currentEvent.setValue(new SliderEvent(z ? SliderEventType.PROGRESS_CHANGE_BY_USER : SliderEventType.PROGRESS_CHANGE_BY_PROGRAM, f));
    }

    public final void onStartTracking(boolean z) {
        Object value;
        SliderEventType sliderEventType = z ? SliderEventType.STARTED_TRACKING_TOUCH : SliderEventType.STARTED_TRACKING_PROGRAM;
        MutableStateFlow mutableStateFlow = this._currentEvent;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, new SliderEvent(sliderEventType, ((SliderEvent) value).getCurrentProgress())));
    }

    public final void onStopTracking(boolean z) {
        Object value;
        SliderEventType sliderEventType = z ? SliderEventType.STOPPED_TRACKING_TOUCH : SliderEventType.STOPPED_TRACKING_PROGRAM;
        MutableStateFlow mutableStateFlow = this._currentEvent;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, new SliderEvent(sliderEventType, ((SliderEvent) value).getCurrentProgress())));
    }

    @Override // com.android.systemui.haptics.slider.SliderEventProducer
    public Flow produceEvents() {
        return FlowKt.asStateFlow(this._currentEvent);
    }

    public final void resetWithProgress(float f) {
        this._currentEvent.setValue(new SliderEvent(SliderEventType.NOTHING, f));
    }
}
