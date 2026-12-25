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
public final class PrimaryBouncerToDozingTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public PrimaryBouncerToDozingTransitionViewModel(BlurConfig blurConfig, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, DozingTransitionFlows dozingTransitionFlows) {
        this.blurConfig = blurConfig;
        FromPrimaryBouncerTransitionInteractor.Companion companion = FromPrimaryBouncerTransitionInteractor.Companion;
        long jM6010getTO_DOZING_DURATIONUwyO8pc = companion.m6010getTO_DOZING_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        OverlayKey overlayKey = Overlays.Bouncer;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6010getTO_DOZING_DURATIONUwyO8pc, companion2.create(overlayKey, keyguardState));
        KeyguardState keyguardState2 = KeyguardState.PRIMARY_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = flowBuilderM6020setupVtjQ1oo.setupWithoutSceneContainer(companion2.create(keyguardState2, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new PrimaryBouncerToDozingTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        long jM6010getTO_DOZING_DURATIONUwyO8pc2 = companion.m6010getTO_DOZING_DURATIONUwyO8pc();
        PrimaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda0 = new PrimaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda0();
        primaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda1 = new PrimaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda1();
        primaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM6010getTO_DOZING_DURATIONUwyO8pc2, primaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda0, 0L, null, null, primaryBouncerToDozingTransitionViewModel$$ExternalSyntheticLambda1, null, null, 220);
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
        this.lockscreenAlpha = dozingTransitionFlows.lockscreenAlpha(keyguardState2);
        this.nonAuthUIAlpha = dozingTransitionFlows.nonAuthUIAlpha(keyguardState2);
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

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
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
