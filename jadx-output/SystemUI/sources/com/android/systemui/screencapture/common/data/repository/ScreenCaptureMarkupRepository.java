package com.android.systemui.screencapture.common.data.repository;

import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureMarkupRepository {
    private final MutableStateFlow _color;
    private final MutableStateFlow _enabled;
    private final StateFlow color;
    private final StateFlow enabled;

    public ScreenCaptureMarkupRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._enabled = MutableStateFlow;
        this.enabled = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._color = MutableStateFlow2;
        this.color = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final StateFlow getColor() {
        return this.color;
    }

    public final StateFlow getEnabled() {
        return this.enabled;
    }

    public final void setColor(int i) {
        this._color.setValue(Integer.valueOf(i));
    }

    public final void setEnabled(boolean z) {
        this._enabled.setValue(Boolean.valueOf(z));
    }
}
