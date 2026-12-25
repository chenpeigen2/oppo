package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DozingToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    private final Flow clockDozeAmount;
    private final Flow deviceEntryBackgroundViewAlpha;
    private final Flow deviceEntryParentViewAlpha;
    private final Flow lockscreenAlpha;
    private final Flow nonAuthUIAlpha;
    private final Flow shortcutsAlpha;
    private final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public DozingToLockscreenTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, DozingTransitionFlows dozingTransitionFlows) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM6020setupVtjQ1oo = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(FromDozingTransitionInteractor.Companion.m5976getTO_LOCKSCREEN_DURATIONUwyO8pc(), Edge.Companion.create(KeyguardState.DOZING, KeyguardState.LOCKSCREEN));
        this.transitionAnimation = flowBuilderM6020setupVtjQ1oo;
        Duration.Companion companion = Duration.Companion;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilderM6020setupVtjQ1oo, DurationKt.toDuration(150, DurationUnit.MILLISECONDS), new DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda2(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 236);
        this.lockscreenAlpha = flowBuilderM6020setupVtjQ1oo.immediatelyTransitionTo(1.0f);
        this.nonAuthUIAlpha = FlowKt.transformLatest(dozingTransitionFlows.getWasHiddenAuthUIShowingWhileDozing(), new DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        this.clockDozeAmount = FlowKt.transformLatest(dozingTransitionFlows.getWasHiddenAuthUIShowingWhileDozing(), new DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2(null, this));
        this.deviceEntryBackgroundViewAlpha = flowBuilderM6020setupVtjQ1oo.immediatelyTransitionTo(1.0f);
        this.deviceEntryParentViewAlpha = flowBuilderM6020setupVtjQ1oo.immediatelyTransitionTo(1.0f);
    }

    @Deprecated
    public static /* synthetic */ void getLockscreenAlpha$annotations() {
    }

    public final Flow getClockDozeAmount() {
        return this.clockDozeAmount;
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

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        long jM5976getTO_LOCKSCREEN_DURATIONUwyO8pc = FromDozingTransitionInteractor.Companion.m5976getTO_LOCKSCREEN_DURATIONUwyO8pc();
        DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0();
        dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1 = new DozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1();
        dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, jM5976getTO_LOCKSCREEN_DURATIONUwyO8pc, dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, dozingToLockscreenTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 244);
    }
}
