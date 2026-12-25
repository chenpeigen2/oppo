package com.android.keyguard;

import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$3$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AuthenticationInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return this.f$0.triggerAuthWarmUp((Continuation) obj);
    }
}
