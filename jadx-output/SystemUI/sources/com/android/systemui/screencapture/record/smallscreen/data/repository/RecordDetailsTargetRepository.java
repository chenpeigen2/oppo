package com.android.systemui.screencapture.record.smallscreen.data.repository;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RecordDetailsTargetRepository {
    private final MutableStateFlow _currentlySelectedTask;
    private final MutableStateFlow _selectedIndex;
    private final StateFlow currentlySelectedTask;
    private final StateFlow selectedIndex;

    public RecordDetailsTargetRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._currentlySelectedTask = MutableStateFlow;
        this.currentlySelectedTask = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(0);
        this._selectedIndex = MutableStateFlow2;
        this.selectedIndex = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final StateFlow getCurrentlySelectedTask() {
        return this.currentlySelectedTask;
    }

    public final StateFlow getSelectedIndex() {
        return this.selectedIndex;
    }

    public final void selectIndex(int i) {
        this._selectedIndex.setValue(Integer.valueOf(i));
    }

    public final void selectTask(ScreenCaptureRecentTask screenCaptureRecentTask) {
        this._currentlySelectedTask.setValue(screenCaptureRecentTask);
    }
}
