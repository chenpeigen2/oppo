package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerToOccludedTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AlternateBouncerToOccludedTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5965getTO_OCCLUDED_DURATIONUwyO8pc = FromAlternateBouncerTransitionInteractor.Companion.m5965getTO_OCCLUDED_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5965getTO_OCCLUDED_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Occluded)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.OCCLUDED));
        this.transitionAnimation = flowBuilder;
        this.lockscreenAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }
}
