package com.android.systemui.flags;

import com.android.systemui.flags.ConditionalRestarter;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotOccludedCondition implements ConditionalRestarter.Condition {
    private final Lazy keyguardTransitionInteractorLazy;
    private final Lazy sceneInteractorProvider;

    public NotOccludedCondition(Lazy lazy, Lazy lazy2) {
        this.keyguardTransitionInteractorLazy = lazy;
        this.sceneInteractorProvider = lazy2;
    }

    @Override // com.android.systemui.flags.ConditionalRestarter.Condition
    public Flow getCanRestartNow() {
        Flow flowTransitionValue = ((KeyguardTransitionInteractor) this.keyguardTransitionInteractorLazy.get()).transitionValue(KeyguardState.OCCLUDED);
        NotOccludedCondition$special$$inlined$map$2 notOccludedCondition$special$$inlined$map$2 = new NotOccludedCondition$special$$inlined$map$2();
        notOccludedCondition$special$$inlined$map$2.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        return notOccludedCondition$special$$inlined$map$2;
    }
}
