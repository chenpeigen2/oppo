package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.IIdentityCheckStateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ PromptSelectorInteractorImpl f$0;
    public /* synthetic */ PromptSelectorInteractorImpl$watchRangingState$1$identityCheckStateListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.f$0;
        IIdentityCheckStateListener iIdentityCheckStateListener = this.f$1;
        BiometricManager biometricManager = promptSelectorInteractorImpl.biometricManager;
        if (biometricManager != null) {
            biometricManager.unregisterIdentityCheckStateListener(iIdentityCheckStateListener);
        }
        return Unit.INSTANCE;
    }
}
