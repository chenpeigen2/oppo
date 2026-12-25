package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubToEditModeTransitionViewModel implements GlanceableHubTransition {
    private final Flow windowBlurRadius;

    public GlanceableHubToEditModeTransitionViewModel(BlurConfig blurConfig, CommunalSceneInteractor communalSceneInteractor) {
        StateFlow editModeState = communalSceneInteractor.getEditModeState();
        GlanceableHubToEditModeTransitionViewModel$special$$inlined$map$1 glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1 = new GlanceableHubToEditModeTransitionViewModel$special$$inlined$map$1();
        glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = editModeState;
        glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1.$blurConfig$inlined = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = FlowKt.drop(FlowKt.distinctUntilChanged(glanceableHubToEditModeTransitionViewModel$special$$inlined$map$1), 1);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public /* bridge */ /* synthetic */ Flow getZoomOut() {
        return super.getZoomOut();
    }
}
