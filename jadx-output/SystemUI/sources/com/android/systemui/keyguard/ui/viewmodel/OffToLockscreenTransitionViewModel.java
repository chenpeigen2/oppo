package com.android.systemui.keyguard.ui.viewmodel;

import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OffToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    public final double alphaStartAt;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public OffToLockscreenTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(300, durationUnit);
        long duration2 = DurationKt.toDuration(633, durationUnit);
        this.alphaStartAt = Duration.m11082divLRDsOJo(duration, Duration.m11094plusLRDsOJo(duration2, duration));
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(Duration.m11094plusLRDsOJo(duration, duration2), Edge.Companion.create(KeyguardState.OFF, KeyguardState.LOCKSCREEN));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, duration2, new OffToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(), duration, null, null, null, Interpolators.EMPHASIZED_ACCELERATE, null, 184);
        this.lockscreenAlpha = flowM6021sharedFlow74qcysc$default;
        this.shortcutsAlpha = flowM6021sharedFlow74qcysc$default;
        this.deviceEntryParentViewAlpha = flowM6021sharedFlow74qcysc$default;
        this.deviceEntryBackgroundViewAlpha = flowM6021sharedFlow74qcysc$default;
    }

    public final double getAlphaStartAt() {
        return this.alphaStartAt;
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
