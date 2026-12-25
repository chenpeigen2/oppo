package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FromAodTransitionInteractor$listenForAodToPrimaryBouncer$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromAodTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(!BiometricUnlockMode.Companion.isWakeAndDismiss(((BiometricUnlockModel) this.f$0.getKeyguardInteractor().getBiometricUnlockState().getValue()).getMode()) && ((Boolean) obj).booleanValue());
    }
}
