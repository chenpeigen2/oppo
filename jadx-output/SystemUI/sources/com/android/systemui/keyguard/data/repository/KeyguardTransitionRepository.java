package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardTransitionRepository {
    Object emitInitialStepsFromOff(KeyguardState keyguardState, boolean z, Continuation continuation);

    Object forceFinishCurrentTransition(Continuation continuation);

    TransitionInfo getCurrentTransitionInfo();

    Flow getTransitions();

    Object startTransition(TransitionInfo transitionInfo, Continuation continuation);

    default Flow transition(KeyguardState keyguardState, KeyguardState keyguardState2) {
        Flow transitions = getTransitions();
        KeyguardTransitionRepository$transition$$inlined$filter$1 keyguardTransitionRepository$transition$$inlined$filter$1 = new KeyguardTransitionRepository$transition$$inlined$filter$1();
        keyguardTransitionRepository$transition$$inlined$filter$1.$this_unsafeTransform$inlined = transitions;
        keyguardTransitionRepository$transition$$inlined$filter$1.$from$inlined = keyguardState;
        keyguardTransitionRepository$transition$$inlined$filter$1.$to$inlined = keyguardState2;
        VarHandle.storeStoreFence();
        return keyguardTransitionRepository$transition$$inlined$filter$1;
    }

    Object updateTransition(UUID uuid, float f, TransitionState transitionState, Continuation continuation);
}
