package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenToDozingTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public LockscreenToDozingTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, DozingTransitionFlows dozingTransitionFlows) {
        FromLockscreenTransitionInteractor.Companion companion = FromLockscreenTransitionInteractor.Companion;
        long jM5997getTO_DOZING_DURATIONUwyO8pc = companion.m5997getTO_DOZING_DURATIONUwyO8pc();
        Edge.Companion companion2 = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(jM5997getTO_DOZING_DURATIONUwyO8pc, companion2.create(keyguardState, KeyguardState.DOZING));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        this.lockscreenAlpha = dozingTransitionFlows.lockscreenAlpha(keyguardState);
        this.nonAuthUIAlpha = dozingTransitionFlows.nonAuthUIAlpha(keyguardState);
        Duration.Companion companion3 = Duration.Companion;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, DurationKt.toDuration(250, DurationUnit.MILLISECONDS), new LockscreenToDozingTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, companion.m5997getTO_DOZING_DURATIONUwyO8pc(), new DozingToDreamingTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new LockscreenToDozingTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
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

    public final Flow getShortcutsAlpha() {
        return this.shortcutsAlpha;
    }
}
