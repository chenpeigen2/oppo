package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FromLockscreenTransitionInteractor$listenForLockscreenToAodOrDozing$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromLockscreenTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransitionStep transitionStep = (TransitionStep) obj;
        Object value = this.f$0.getKeyguardInteractor().getAsleepKeyguardState().getValue();
        KeyguardState keyguardState = KeyguardState.AOD;
        return (value == keyguardState && transitionStep.getFrom() == keyguardState) ? TransitionModeOnCanceled.REVERSE : TransitionModeOnCanceled.LAST_VALUE;
    }
}
