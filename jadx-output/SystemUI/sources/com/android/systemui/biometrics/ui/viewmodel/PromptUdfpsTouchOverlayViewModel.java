package com.android.systemui.biometrics.ui.viewmodel;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptUdfpsTouchOverlayViewModel implements UdfpsTouchOverlayViewModel {
    private final Flow shouldHandleTouches = StateFlowKt.MutableStateFlow(Boolean.TRUE);

    @Override // com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel
    public Flow getShouldHandleTouches() {
        return this.shouldHandleTouches;
    }
}
