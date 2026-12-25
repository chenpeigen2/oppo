package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerToPrimaryBouncerTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final Flow alphaFlow;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow notificationAlpha;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public AlternateBouncerToPrimaryBouncerTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, BlurConfig blurConfig) {
        FromAlternateBouncerTransitionInteractor.Companion companion = FromAlternateBouncerTransitionInteractor.Companion;
        long jM5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc = companion.m5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc, companion2.create(keyguardState, Overlays.Bouncer)).setupWithoutSceneContainer(companion2.create(keyguardState, KeyguardState.PRIMARY_BOUNCER));
        this.transitionAnimation = flowBuilder;
        this.alphaFlow = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc(), new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, null, null, null, null, 252);
        this.lockscreenAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        Duration.Companion companion3 = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(1, durationUnit), new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 252);
        long duration = DurationKt.toDuration(1, durationUnit);
        AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2 alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2 = new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2();
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, duration, alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2, null, null, null, 252);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        long jM5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc2 = companion.m5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc();
        AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 = new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3();
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3.f$0 = blurConfig;
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4 alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4 = new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4();
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, jM5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc2, alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3, null, null, alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4, 220);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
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
