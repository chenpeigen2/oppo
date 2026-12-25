package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromDozingTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DozingTransitionFlows {
    private final KeyguardTransitionAnimationFlow.FlowBuilder dozingToLockscreenTransitionAnimation;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final Flow nonAuthUIAlpha = nonAuthUIAlpha(null, true);
    private final Flow wasHiddenAuthUIShowingWhileDozing;

    public DozingTransitionFlows(KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.dozingToLockscreenTransitionAnimation = keyguardTransitionAnimationFlow.m6020setupVtjQ1oo(FromDozingTransitionInteractor.Companion.m5976getTO_LOCKSCREEN_DURATIONUwyO8pc(), Edge.Companion.create(KeyguardState.DOZING, KeyguardState.LOCKSCREEN));
        Flow flowLockscreenAlpha = lockscreenAlpha(null);
        DozingTransitionFlows$special$$inlined$map$1 dozingTransitionFlows$special$$inlined$map$1 = new DozingTransitionFlows$special$$inlined$map$1(0);
        dozingTransitionFlows$special$$inlined$map$1.$this_unsafeTransform$inlined = flowLockscreenAlpha;
        VarHandle.storeStoreFence();
        Flow flowNonAuthUIAlpha = nonAuthUIAlpha(null);
        DozingTransitionFlows$special$$inlined$map$1 dozingTransitionFlows$special$$inlined$map$12 = new DozingTransitionFlows$special$$inlined$map$1(1);
        dozingTransitionFlows$special$$inlined$map$12.$this_unsafeTransform$inlined = flowNonAuthUIAlpha;
        VarHandle.storeStoreFence();
        this.wasHiddenAuthUIShowingWhileDozing = FlowKt.onStart(FlowKt.distinctUntilChanged(FlowKt.combine(dozingTransitionFlows$special$$inlined$map$1, dozingTransitionFlows$special$$inlined$map$12, new DozingTransitionFlows$wasHiddenAuthUIShowingWhileDozing$3(3, null))), new DozingTransitionFlows$wasHiddenAuthUIShowingWhileDozing$4(2, null));
    }

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
    }

    public final Flow getWasHiddenAuthUIShowingWhileDozing() {
        return this.wasHiddenAuthUIShowingWhileDozing;
    }

    public final Flow lockscreenAlpha(KeyguardState keyguardState) {
        StateFlow startedKeyguardTransitionStep = this.keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 = new DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1(1);
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$from$inlined = keyguardState;
        VarHandle.storeStoreFence();
        return FlowKt.transformLatest(dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1, new DozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow nonAuthUIAlpha(KeyguardState keyguardState, boolean z) {
        StateFlow startedKeyguardTransitionStep = this.keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 = new DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1(0);
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$from$inlined = keyguardState;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.transformLatest(dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1, new DozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1(null, this, z)));
    }

    public final Flow nonAuthUIAlpha(KeyguardState keyguardState) {
        return nonAuthUIAlpha(keyguardState, false);
    }
}
