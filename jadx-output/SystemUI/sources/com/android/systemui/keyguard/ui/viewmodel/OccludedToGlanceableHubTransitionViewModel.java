package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OccludedToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    private final GlanceableHubBlurComponent.Factory blurFactory;
    private final Flow deviceEntryParentViewAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public OccludedToGlanceableHubTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, GlanceableHubBlurComponent.Factory factory) {
        this.blurFactory = factory;
        long jM6006getTO_GLANCEABLE_HUB_DURATIONUwyO8pc = FromOccludedTransitionInteractor.Companion.m6006getTO_GLANCEABLE_HUB_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM6006getTO_GLANCEABLE_HUB_DURATIONUwyO8pc, companion.getINVALID()).setupWithoutSceneContainer(companion.create(KeyguardState.OCCLUDED, KeyguardState.GLANCEABLE_HUB));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getEnterBlurRadius();
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public /* bridge */ /* synthetic */ Flow getZoomOut() {
        return super.getZoomOut();
    }
}
