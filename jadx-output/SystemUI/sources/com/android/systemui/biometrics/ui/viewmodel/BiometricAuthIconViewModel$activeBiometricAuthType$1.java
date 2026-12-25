package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BiometricAuthIconViewModel$activeBiometricAuthType$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$activeBiometricAuthType$1 biometricAuthIconViewModel$activeBiometricAuthType$1 = new BiometricAuthIconViewModel$activeBiometricAuthType$1(3, (Continuation) obj3);
        biometricAuthIconViewModel$activeBiometricAuthType$1.L$0 = (BiometricModalities) obj;
        biometricAuthIconViewModel$activeBiometricAuthType$1.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$activeBiometricAuthType$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BiometricModalities biometricModalities = (BiometricModalities) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (biometricModalities.getHasFace() && biometricModalities.getHasSfps() && !z) ? BiometricAuthIconViewModel.BiometricAuthModalities.SfpsCoex : (!biometricModalities.getHasFaceAndFingerprint() || z) ? (biometricModalities.getHasFaceOnly() || z) ? BiometricAuthIconViewModel.BiometricAuthModalities.Face : (biometricModalities.getHasFingerprintOnly() && biometricModalities.getHasSfps()) ? BiometricAuthIconViewModel.BiometricAuthModalities.Sfps : biometricModalities.getHasFingerprintOnly() ? BiometricAuthIconViewModel.BiometricAuthModalities.NonSfps : BiometricAuthIconViewModel.BiometricAuthModalities.None : BiometricAuthIconViewModel.BiometricAuthModalities.NonSfpsCoex;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
