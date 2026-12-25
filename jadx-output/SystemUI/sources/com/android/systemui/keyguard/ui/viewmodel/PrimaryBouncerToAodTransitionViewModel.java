package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.OverlayKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrimaryBouncerToAodTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public PrimaryBouncerToAodTransitionViewModel(BlurConfig blurConfig, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.blurConfig = blurConfig;
        FromPrimaryBouncerTransitionInteractor.Companion companion = FromPrimaryBouncerTransitionInteractor.Companion;
        long jM6009getTO_AOD_DURATIONUwyO8pc = companion.m6009getTO_AOD_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        OverlayKey overlayKey = Overlays.Bouncer;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6009getTO_AOD_DURATIONUwyO8pc, companion2.create(overlayKey, keyguardState)).setupWithoutSceneContainer(companion2.create(KeyguardState.PRIMARY_BOUNCER, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        this.lockscreenAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, companion.m6009getTO_AOD_DURATIONUwyO8pc(), new PrimaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, null, null, null, null, 252);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new PrimaryBouncerToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        long jM6009getTO_AOD_DURATIONUwyO8pc2 = companion.m6009getTO_AOD_DURATIONUwyO8pc();
        PrimaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1 = new PrimaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1();
        primaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2 primaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2 = new PrimaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2();
        primaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM6009getTO_AOD_DURATIONUwyO8pc2, primaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1, 0L, null, null, primaryBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2, null, null, 220);
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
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
