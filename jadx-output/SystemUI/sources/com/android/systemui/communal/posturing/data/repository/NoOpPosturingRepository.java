package com.android.systemui.communal.posturing.data.repository;

import com.android.systemui.communal.posturing.data.model.PositionState;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoOpPosturingRepository implements PosturingRepository {
    private final Flow positionState = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(new PositionState()));

    @Override // com.android.systemui.communal.posturing.data.repository.PosturingRepository
    public Flow getPositionState() {
        return this.positionState;
    }
}
