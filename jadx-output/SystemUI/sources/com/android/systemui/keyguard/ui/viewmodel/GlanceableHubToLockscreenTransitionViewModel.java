package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.dagger.GlanceableHubBlurComponent;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GlanceableHubToLockscreenTransitionViewModel implements GlanceableHubTransition, DeviceEntryIconTransition {
    private final GlanceableHubBlurComponent.Factory blurFactory;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow keyguardAlpha;
    private final Flow keyguardTranslationX;
    private final Flow notificationAlpha;
    private final Flow notificationTranslationX;
    private final Flow shortcutsAlpha;
    private final Flow showUmo;
    private final Flow statusBarAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    private final StateFlow willRotateToPortraitInTransition;
    private final Flow windowBlurRadius;
    private final Flow zoomOut;

    public GlanceableHubToLockscreenTransitionViewModel(CoroutineScope coroutineScope, ConfigurationInteractor configurationInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, GlanceableHubBlurComponent.Factory factory) {
        this.blurFactory = factory;
        long jM5987getTO_LOCKSCREEN_DURATIONUwyO8pc = FromGlanceableHubTransitionInteractor.Companion.m5987getTO_LOCKSCREEN_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5987getTO_LOCKSCREEN_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion.create(KeyguardState.GLANCEABLE_HUB, keyguardState));
        this.transitionAnimation = flowBuilder;
        StateFlow stateFlowStateIn = FlowKt.stateIn(!communalSettingsInteractor.isV2FlagEnabled() ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.flowCombineTransform(communalSceneInteractor.isIdleOnCommunal(), communalSceneInteractor.getWillRotateToPortrait(), new GlanceableHubToLockscreenTransitionViewModel$willRotateToPortraitInTransition$1(4, null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        this.willRotateToPortraitInTransition = stateFlowStateIn;
        this.windowBlurRadius = factory.create(flowBuilder).getBlurProvider().getExitBlurRadius();
        Flow flowTransformLatest = FlowKt.transformLatest(stateFlowStateIn, new GlanceableHubToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$1(null, this, communalSceneInteractor));
        this.keyguardAlpha = flowTransformLatest;
        GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1 glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1 = new GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1(0);
        glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        this.showUmo = glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1;
        Flow flowEmptyFlow = FlowKt.emptyFlow();
        this.keyguardTranslationX = flowEmptyFlow;
        this.notificationAlpha = flowTransformLatest;
        this.shortcutsAlpha = flowTransformLatest;
        this.statusBarAlpha = flowTransformLatest;
        GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1 glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$12 = new GlanceableHubToLockscreenTransitionViewModel$special$$inlined$map$1(1);
        glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowEmptyFlow;
        VarHandle.storeStoreFence();
        this.notificationTranslationX = FlowKt.filterNotNull(glanceableHubToLockscreenTransitionViewModel$special$$inlined$map$12);
        this.deviceEntryBackgroundViewAlpha = flowTransformLatest;
        this.deviceEntryParentViewAlpha = flowTransformLatest;
        this.zoomOut = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, 0L, new GlanceableHubToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, "GLANCEABLE_HUB->LOCKSCREEN: zoomOut", 77);
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow getKeyguardAlpha() {
        return this.keyguardAlpha;
    }

    public final Flow getKeyguardTranslationX() {
        return this.keyguardTranslationX;
    }

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
    }

    public final Flow getNotificationTranslationX() {
        return this.notificationTranslationX;
    }

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }

    public final Flow getShowUmo() {
        return this.showUmo;
    }

    public final Flow getStatusBarAlpha() {
        return this.statusBarAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.GlanceableHubTransition
    public Flow getZoomOut() {
        return this.zoomOut;
    }
}
