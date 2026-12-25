package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GlanceableHubToDozingTransitionViewModel implements GlanceableHubTransition {
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final Flow windowBlurRadius;

    public GlanceableHubToDozingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, GlanceableHubBlurComponent.Factory factory, DozingTransitionFlows dozingTransitionFlows) {
        long jM5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc = FromDozingTransitionInteractor.Companion.m5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState));
        KeyguardState keyguardState2 = KeyguardState.GLANCEABLE_HUB;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = flowBuilderM6020setupVtjQ1oo.setupWithoutSceneContainer(companion.create(keyguardState2, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getExitBlurRadius();
        this.lockscreenAlpha = dozingTransitionFlows.lockscreenAlpha(keyguardState2);
        this.nonAuthUIAlpha = dozingTransitionFlows.nonAuthUIAlpha(keyguardState2);
    }

    public final Flow getLockscreenAlpha() {
        return this.lockscreenAlpha;
    }

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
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
