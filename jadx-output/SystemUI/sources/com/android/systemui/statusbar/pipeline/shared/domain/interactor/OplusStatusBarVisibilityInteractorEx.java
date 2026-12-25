package com.android.systemui.statusbar.pipeline.shared.domain.interactor;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusStatusBarVisibilityInteractorEx {
    private final StateFlow miniCapsuleShowing = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    public StateFlow getMiniCapsuleShowing() {
        return this.miniCapsuleShowing;
    }

    public Flow getOplusHomeStatusBarAllowed(Flow flow) {
        return flow;
    }
}
