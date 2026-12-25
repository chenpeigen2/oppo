package com.android.systemui.securelockdevice.ui.viewmodel;

import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SecureLockDeviceBiometricAuthContentViewModel.access$hasFingerprint(this.this$0, this);
    }
}
