package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class GlanceableHubToPrimaryBouncerTransitionViewModel implements PrimaryBouncerTransition {
    private final BlurConfig blurConfig;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final KeyguardStateController keyguardStateController;
    private final Flow notificationBlurRadius;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public static Float $r8$lambda$TUMsTdC_HEcC67udRNAprIdNyNk(GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, boolean z) {
        if (z) {
            return Float.valueOf(glanceableHubToPrimaryBouncerTransitionViewModel.blurConfig.getMaxBlurRadiusPx());
        }
        return null;
    }

    public GlanceableHubToPrimaryBouncerTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardStateController keyguardStateController) {
        this.blurConfig = blurConfig;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.keyguardStateController = keyguardStateController;
        long jM5986getTO_BOUNCER_DURATIONUwyO8pc = FromGlanceableHubTransitionInteractor.Companion.m5986getTO_BOUNCER_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5986getTO_BOUNCER_DURATIONUwyO8pc, companion.getINVALID()).setupWithoutSceneContainer(companion.create(KeyguardState.GLANCEABLE_HUB, KeyguardState.PRIMARY_BOUNCER));
        this.transitionAnimation = flowBuilder;
        Flow communalBackground = communalSettingsInteractor.getCommunalBackground();
        GlanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1 glanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1 = new GlanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1();
        glanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = communalBackground;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = FlowKt.transformLatest(glanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1, new GlanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        GlanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 glanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new GlanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0();
        glanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, 0L, glanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, null, null, null, 253);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    public final boolean willDelayAppearAnimation(boolean z) {
        return this.communalSettingsInteractor.isV2FlagEnabled() && ((Boolean) this.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue() && !((KeyguardStateControllerImpl) this.keyguardStateController).mOplusKeyguardStateController.isKeyguardScreenRotationAllowed() && z;
    }
}
