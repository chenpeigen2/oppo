package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrimaryBouncerToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    private final Flow deviceEntryParentViewAlpha;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public PrimaryBouncerToGlanceableHubTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, CommunalSettingsInteractor communalSettingsInteractor) {
        long jM6012getTO_GLANCEABLE_HUB_DURATIONUwyO8pc = FromPrimaryBouncerTransitionInteractor.Companion.m6012getTO_GLANCEABLE_HUB_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6012getTO_GLANCEABLE_HUB_DURATIONUwyO8pc, companion.getINVALID()).setupWithoutSceneContainer(companion.create(KeyguardState.PRIMARY_BOUNCER, KeyguardState.GLANCEABLE_HUB));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        Flow communalBackground = communalSettingsInteractor.getCommunalBackground();
        PrimaryBouncerToGlanceableHubTransitionViewModel$special$$inlined$filter$1 primaryBouncerToGlanceableHubTransitionViewModel$special$$inlined$filter$1 = new PrimaryBouncerToGlanceableHubTransitionViewModel$special$$inlined$filter$1();
        primaryBouncerToGlanceableHubTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = communalBackground;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = FlowKt.transformLatest(primaryBouncerToGlanceableHubTransitionViewModel$special$$inlined$filter$1, new PrimaryBouncerToGlanceableHubTransitionViewModel$special$$inlined$flatMapLatest$1(null, this, blurConfig));
        this.notificationBlurRadius = flowBuilder.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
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
