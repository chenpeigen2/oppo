package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.keyguard.shared.model.AcquiredFingerprintAuthenticationStatus;
import com.android.systemui.keyguard.shared.model.FingerprintAuthenticationStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PromptViewModel$hasFingerBeenAcquired$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromptViewModel$hasFingerBeenAcquired$1 promptViewModel$hasFingerBeenAcquired$1 = new PromptViewModel$hasFingerBeenAcquired$1(3, (Continuation) obj3);
        promptViewModel$hasFingerBeenAcquired$1.L$0 = (FingerprintAuthenticationStatus) obj;
        promptViewModel$hasFingerBeenAcquired$1.L$1 = (BiometricModalities) obj2;
        return promptViewModel$hasFingerBeenAcquired$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FingerprintAuthenticationStatus fingerprintAuthenticationStatus = (FingerprintAuthenticationStatus) this.L$0;
        BiometricModalities biometricModalities = (BiometricModalities) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(biometricModalities.getHasSfps() && (fingerprintAuthenticationStatus instanceof AcquiredFingerprintAuthenticationStatus) && ((AcquiredFingerprintAuthenticationStatus) fingerprintAuthenticationStatus).getAcquiredInfo() == 7);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
