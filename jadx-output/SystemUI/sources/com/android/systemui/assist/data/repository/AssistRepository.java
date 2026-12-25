package com.android.systemui.assist.data.repository;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AssistRepository {
    private final MutableSharedFlow _latestInvocationType;
    private final SharedFlow latestInvocationType;

    public AssistRepository() {
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this._latestInvocationType = mutableSharedFlowMutableSharedFlow$default;
        this.latestInvocationType = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public final SharedFlow getLatestInvocationType() {
        return this.latestInvocationType;
    }

    public final void setLatestInvocationType(int i) {
        this._latestInvocationType.tryEmit(Integer.valueOf(i));
    }
}
