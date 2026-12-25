package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OccludedToPrimaryBouncerTransitionViewModel implements PrimaryBouncerTransition {
    private final Flow lockscreenAlpha;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public OccludedToPrimaryBouncerTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM6008getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc = FromOccludedTransitionInteractor.Companion.m6008getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6008getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc, companion.getINVALID()).setupWithoutSceneContainer(companion.create(KeyguardState.OCCLUDED, KeyguardState.PRIMARY_BOUNCER));
        this.transitionAnimation = flowBuilder;
        this.lockscreenAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        Duration.Companion companion2 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(1, durationUnit);
        OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(0);
        occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration, occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, null, null, null, 252);
        long duration2 = DurationKt.toDuration(1, durationUnit);
        OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda02 = new OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(1);
        occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda02.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration2, occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda02, null, null, null, 252);
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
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
