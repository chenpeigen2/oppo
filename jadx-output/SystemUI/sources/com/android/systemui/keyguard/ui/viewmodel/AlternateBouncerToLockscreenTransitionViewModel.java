package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AlternateBouncerToLockscreenTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(FromAlternateBouncerTransitionInteractor.Companion.m5964getTO_LOCKSCREEN_DURATIONUwyO8pc(), Edge.Companion.create(KeyguardState.ALTERNATE_BOUNCER, KeyguardState.LOCKSCREEN));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        this.deviceEntryBackgroundViewAlpha = flowBuilderM6020setupVtjQ1oo.immediatelyTransitionTo(1.0f);
        this.deviceEntryParentViewAlpha = flowBuilderM6020setupVtjQ1oo.immediatelyTransitionTo(1.0f);
    }

    public final Flow getDeviceEntryBackgroundViewAlpha() {
        return this.deviceEntryBackgroundViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(250, DurationUnit.MILLISECONDS);
        AlternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AlternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0();
        alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AlternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new AlternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1();
        alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, duration, alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, alternateBouncerToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 244);
    }
}
