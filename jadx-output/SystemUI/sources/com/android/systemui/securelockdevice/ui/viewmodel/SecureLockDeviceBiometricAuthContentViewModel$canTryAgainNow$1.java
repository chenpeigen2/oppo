package com.android.systemui.securelockdevice.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1 secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1 = new SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1(4, (Continuation) obj4);
        secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.Z$0 = zBooleanValue;
        secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.L$0 = (PromptAuthState) obj2;
        secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.Z$1 = zBooleanValue2;
        return secureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        PromptAuthState promptAuthState = (PromptAuthState) this.L$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(z && z2 && !promptAuthState.isAuthenticated);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
