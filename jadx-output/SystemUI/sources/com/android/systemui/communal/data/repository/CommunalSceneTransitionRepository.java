package com.android.systemui.communal.data.repository;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSceneTransitionRepository {
    private final MutableStateFlow nextLockscreenTargetState = StateFlowKt.MutableStateFlow(null);

    public final MutableStateFlow getNextLockscreenTargetState() {
        return this.nextLockscreenTargetState;
    }
}
