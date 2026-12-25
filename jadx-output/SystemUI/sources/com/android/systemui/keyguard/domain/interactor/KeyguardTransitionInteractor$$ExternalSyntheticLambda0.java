package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardTransitionInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardTransitionInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                TransitionStep transitionStep = (TransitionStep) obj;
                KeyguardTransitionInteractor.Companion companion = KeyguardTransitionInteractor.Companion;
                return transitionStep.getTransitionState() == TransitionState.FINISHED ? transitionStep.getTo() : transitionStep.getFrom();
            default:
                KeyguardTransitionInteractor.Companion companion2 = KeyguardTransitionInteractor.Companion;
                return Boolean.TRUE;
        }
    }
}
