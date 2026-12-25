package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LogContextInteractorImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardTransitionInteractor f$1;
    public /* synthetic */ LogContextInteractorImpl f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.f$1;
        LogContextInteractorImpl logContextInteractorImpl = this.f$2;
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        LogContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1 logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1 = new LogContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1();
        logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1.this$0 = logContextInteractorImpl;
        VarHandle.storeStoreFence();
        return logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1;
    }
}
