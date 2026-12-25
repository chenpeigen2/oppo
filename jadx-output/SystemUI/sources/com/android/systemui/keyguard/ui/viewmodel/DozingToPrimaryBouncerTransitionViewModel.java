package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DozingToPrimaryBouncerTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final Flow notificationAlpha;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public DozingToPrimaryBouncerTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.blurConfig = blurConfig;
        FromDozingTransitionInteractor.Companion companion = FromDozingTransitionInteractor.Companion;
        long jM5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc = companion.m5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc, companion2.create(keyguardState, Overlays.Bouncer)).setupWithoutSceneContainer(companion2.create(keyguardState, KeyguardState.PRIMARY_BOUNCER));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        long jM5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc2 = companion.m5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        DozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 dozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new DozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0();
        dozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 dozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 = new DozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1();
        dozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc2, dozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, 0L, null, null, dozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1, null, null, 220);
        Flow flowImmediatelyTransitionTo = flowBuilder.immediatelyTransitionTo(0.0f);
        this.lockscreenAlpha = flowImmediatelyTransitionTo;
        this.nonAuthUIAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc(), new DozingToDreamingTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 204);
        this.notificationAlpha = flowImmediatelyTransitionTo;
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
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
