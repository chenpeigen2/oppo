package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.DeviceEntryBiometricMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryBiometricAuthInteractor$biometricMode$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        DeviceEntryBiometricAuthInteractor$biometricMode$1 deviceEntryBiometricAuthInteractor$biometricMode$1 = new DeviceEntryBiometricAuthInteractor$biometricMode$1(3, (Continuation) obj3);
        deviceEntryBiometricAuthInteractor$biometricMode$1.Z$0 = zBooleanValue;
        deviceEntryBiometricAuthInteractor$biometricMode$1.Z$1 = zBooleanValue2;
        return deviceEntryBiometricAuthInteractor$biometricMode$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (z && z2) ? DeviceEntryBiometricMode.CO_EXPERIENCE : z ? DeviceEntryBiometricMode.FINGERPRINT_ONLY : z2 ? DeviceEntryBiometricMode.FACE_ONLY : DeviceEntryBiometricMode.NONE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
