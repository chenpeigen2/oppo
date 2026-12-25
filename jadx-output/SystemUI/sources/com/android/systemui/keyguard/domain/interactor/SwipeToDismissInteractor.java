package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.shade.data.repository.ShadeRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SwipeToDismissInteractor {
    private final StateFlow dismissFling;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor transitionInteractor;

    public SwipeToDismissInteractor(CoroutineScope coroutineScope, ShadeRepository shadeRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        SharedFlow currentFling = shadeRepository.getCurrentFling();
        SwipeToDismissInteractor$special$$inlined$filter$1 swipeToDismissInteractor$special$$inlined$filter$1 = new SwipeToDismissInteractor$special$$inlined$filter$1();
        swipeToDismissInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = currentFling;
        swipeToDismissInteractor$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.dismissFling = FlowKt.stateIn(swipeToDismissInteractor$special$$inlined$filter$1, coroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    public final StateFlow getDismissFling() {
        return this.dismissFling;
    }
}
