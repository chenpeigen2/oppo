package com.android.systemui.securelockdevice.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SecureLockDeviceInteractor$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SecureLockDeviceInteractor f$0;
    public /* synthetic */ CoroutineScope f$1;

    public /* synthetic */ SecureLockDeviceInteractor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SecureLockDeviceInteractor secureLockDeviceInteractor = this.f$0;
                CoroutineScope coroutineScope = this.f$1;
                StateFlow enrolledStrongBiometricModalities = secureLockDeviceInteractor.getEnrolledStrongBiometricModalities();
                SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1(2);
                secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = enrolledStrongBiometricModalities;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1, coroutineScope, SharingStarted.Companion.getLazily(), Boolean.FALSE);
            default:
                SecureLockDeviceInteractor secureLockDeviceInteractor2 = this.f$0;
                CoroutineScope coroutineScope2 = this.f$1;
                StateFlow enrolledStrongBiometricModalities2 = secureLockDeviceInteractor2.getEnrolledStrongBiometricModalities();
                SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$12 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1(1);
                secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$12.$this_unsafeTransform$inlined = enrolledStrongBiometricModalities2;
                VarHandle.storeStoreFence();
                return FlowKt.stateIn(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$12, coroutineScope2, SharingStarted.Companion.getLazily(), Boolean.FALSE);
        }
    }
}
