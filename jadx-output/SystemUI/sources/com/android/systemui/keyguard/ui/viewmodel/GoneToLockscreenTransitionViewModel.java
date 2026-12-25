package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.FromGoneTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GoneToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public GoneToLockscreenTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long jM5993getTO_LOCKSCREEN_DURATIONUwyO8pc = FromGoneTransitionInteractor.Companion.m5993getTO_LOCKSCREEN_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5993getTO_LOCKSCREEN_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState)).setupWithoutSceneContainer(companion.create(KeyguardState.GONE, keyguardState));
        this.transitionAnimation = flowBuilder;
        Duration.Companion companion2 = Duration.Companion;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(250, DurationUnit.MILLISECONDS), new GoneToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 204);
        this.shortcutsAlpha = flowM6021sharedFlow74qcysc$default;
        this.lockscreenAlpha = flowM6021sharedFlow74qcysc$default;
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
        this.deviceEntryParentViewAlpha = flowBuilder.immediatelyTransitionTo(1.0f);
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

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }
}
