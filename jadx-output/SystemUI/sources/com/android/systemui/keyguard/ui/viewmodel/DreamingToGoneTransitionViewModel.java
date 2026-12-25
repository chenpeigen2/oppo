package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamingToGoneTransitionViewModel {
    private final Flow lockscreenAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public DreamingToGoneTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5981getTO_GONE_DURATIONUwyO8pc = FromDreamingTransitionInteractor.Companion.m5981getTO_GONE_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5981getTO_GONE_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Gone)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GONE));
        this.transitionAnimation = flowBuilder;
        this.lockscreenAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }
}
