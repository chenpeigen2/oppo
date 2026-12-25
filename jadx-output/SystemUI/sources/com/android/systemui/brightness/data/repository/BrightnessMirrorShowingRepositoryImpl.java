package com.android.systemui.brightness.data.repository;

import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BrightnessMirrorShowingRepositoryImpl implements BrightnessMirrorShowingRepository {
    private final MutableStateFlow _isShowing;
    private final StateFlow isShowing;

    public BrightnessMirrorShowingRepositoryImpl() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isShowing = MutableStateFlow;
        this.isShowing = FlowKt.asStateFlow(MutableStateFlow);
    }

    @Override // com.android.systemui.brightness.data.repository.BrightnessMirrorShowingRepository
    public StateFlow isShowing() {
        return this.isShowing;
    }

    @Override // com.android.systemui.brightness.data.repository.BrightnessMirrorShowingRepository
    public void setMirrorShowing(boolean z) {
        this._isShowing.setValue(Boolean.valueOf(z));
    }
}
