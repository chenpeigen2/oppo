package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InternalKeyguardTransitionInteractor {
    private final KeyguardTransitionRepository repository;

    public InternalKeyguardTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository) {
        this.repository = keyguardTransitionRepository;
    }

    public final TransitionInfo currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.repository.getCurrentTransitionInfo();
    }

    public final Object startTransition(TransitionInfo transitionInfo, Continuation continuation) {
        return this.repository.startTransition(transitionInfo, continuation);
    }

    public final Object updateTransition(UUID uuid, float f, TransitionState transitionState, Continuation continuation) {
        Object objUpdateTransition = this.repository.updateTransition(uuid, f, transitionState, continuation);
        return objUpdateTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateTransition : Unit.INSTANCE;
    }
}
