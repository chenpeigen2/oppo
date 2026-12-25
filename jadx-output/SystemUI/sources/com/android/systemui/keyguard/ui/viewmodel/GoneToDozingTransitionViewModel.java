package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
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
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GoneToDozingTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final Flow notificationAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public GoneToDozingTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, DozingTransitionFlows dozingTransitionFlows) {
        long jM5990getTO_DOZING_DURATIONUwyO8pc = FromGoneTransitionInteractor.Companion.m5990getTO_DOZING_DURATIONUwyO8pc();
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.DOZING;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5990getTO_DOZING_DURATIONUwyO8pc, companion.create(sceneKey, keyguardState));
        KeyguardState keyguardState2 = KeyguardState.GONE;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = flowBuilderM6020setupVtjQ1oo.setupWithoutSceneContainer(companion.create(keyguardState2, keyguardState));
        this.transitionAnimation = flowBuilder;
        this.lockscreenAlpha = dozingTransitionFlows.lockscreenAlpha(keyguardState2);
        this.nonAuthUIAlpha = dozingTransitionFlows.nonAuthUIAlpha(keyguardState2);
        Duration.Companion companion2 = Duration.Companion;
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, DurationKt.toDuration(500, DurationUnit.MILLISECONDS), new GoneToDozingTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), null, null, 220);
        this.deviceEntryBackgroundViewAlpha = flowBuilder.immediatelyTransitionTo(0.0f);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new GoneToDozingTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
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

    public final Flow getNotificationAlpha() {
        return this.notificationAlpha;
    }
}
