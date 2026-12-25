package com.android.systemui.securelockdevice.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BiometricAuthIconViewModel.Factory f$0;
    public /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BiometricAuthIconViewModel.Factory factory = this.f$0;
        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.f$1;
        SecureLockDeviceBiometricAuthContentViewModel.Companion companion = SecureLockDeviceBiometricAuthContentViewModel.Companion;
        return factory.create(null, secureLockDeviceBiometricAuthContentViewModel);
    }
}
