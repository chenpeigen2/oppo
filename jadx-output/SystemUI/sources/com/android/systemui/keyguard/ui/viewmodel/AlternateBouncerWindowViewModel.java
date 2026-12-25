package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerWindowViewModel {
    private final Flow alternateBouncerWindowRequired;
    private final Flow deviceSupportsAlternateBouncer;
    private final Flow isTransitioningToOrFromOrShowingAlternateBouncer;

    public AlternateBouncerWindowViewModel(AlternateBouncerInteractor alternateBouncerInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        StateFlow alternateBouncerSupported = alternateBouncerInteractor.getAlternateBouncerSupported();
        this.deviceSupportsAlternateBouncer = alternateBouncerSupported;
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.ALTERNATE_BOUNCER);
        AlternateBouncerWindowViewModel$special$$inlined$map$1 alternateBouncerWindowViewModel$special$$inlined$map$1 = new AlternateBouncerWindowViewModel$special$$inlined$map$1();
        alternateBouncerWindowViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        this.isTransitioningToOrFromOrShowingAlternateBouncer = FlowKt.distinctUntilChanged(alternateBouncerWindowViewModel$special$$inlined$map$1);
        this.alternateBouncerWindowRequired = FlowKt.transformLatest(alternateBouncerSupported, new AlternateBouncerWindowViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    public final Flow getAlternateBouncerWindowRequired() {
        return this.alternateBouncerWindowRequired;
    }
}
