package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamingToPrimaryBouncerTransitionViewModel implements PrimaryBouncerTransition {
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public DreamingToPrimaryBouncerTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5983getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc = FromDreamingTransitionInteractor.Companion.m5983getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DREAMING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5983getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc, companion.create(keyguardState, Overlays.Bouncer)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.PRIMARY_BOUNCER));
        this.transitionAnimation = flowBuilder;
        this.windowBlurRadius = flowBuilder.immediatelyTransitionTo(blurConfig.getMaxBlurRadiusPx());
        DreamingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 dreamingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new DreamingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0();
        dreamingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, 0L, dreamingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, null, null, null, 253);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
