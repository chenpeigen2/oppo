package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DozingToGlanceableHubTransitionViewModel implements DeviceEntryIconTransition, GlanceableHubTransition {
    private final GlanceableHubBlurComponent.Factory blurFactory;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow notificationAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public DozingToGlanceableHubTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, GlanceableHubBlurComponent.Factory factory) {
        this.blurFactory = factory;
        long jM5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc = FromDozingTransitionInteractor.Companion.m5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc, companion.create(keyguardState, Scenes.Communal)).setupWithoutSceneContainer(companion.create(keyguardState, KeyguardState.GLANCEABLE_HUB));
        this.transitionAnimation = flowBuilder;
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        this.notificationAlpha = FlowKt.flowOf(Float.valueOf(0.0f));
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getEnterBlurRadius();
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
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
