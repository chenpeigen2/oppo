package com.android.systemui.biometrics.domain.interactor;

import android.app.ActivityTaskManager;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class BiometricStatusInteractorImpl$sfpsAuthenticationReason$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ BiometricStatusInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricStatusInteractorImpl$sfpsAuthenticationReason$1(BiometricStatusInteractorImpl biometricStatusInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricStatusInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricStatusInteractorImpl$sfpsAuthenticationReason$1 biometricStatusInteractorImpl$sfpsAuthenticationReason$1 = new BiometricStatusInteractorImpl$sfpsAuthenticationReason$1(this.this$0, (Continuation) obj3);
        biometricStatusInteractorImpl$sfpsAuthenticationReason$1.L$0 = (AuthenticationReason) obj;
        biometricStatusInteractorImpl$sfpsAuthenticationReason$1.L$1 = (FingerprintSensorType) obj2;
        return biometricStatusInteractorImpl$sfpsAuthenticationReason$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthenticationReason authenticationReason = (AuthenticationReason) this.L$0;
        FingerprintSensorType fingerprintSensorType = (FingerprintSensorType) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        fingerprintSensorType.getClass();
        if (fingerprintSensorType == FingerprintSensorType.POWER_BUTTON) {
            ActivityTaskManager activityTaskManager = this.this$0.activityTaskManager;
            if (!Intrinsics.areEqual(authenticationReason, AuthenticationReason.DeviceEntryAuthentication.INSTANCE) && (!Intrinsics.areEqual(authenticationReason, new AuthenticationReason.SettingsAuthentication(AuthenticationReason.SettingsOperations.OTHER)) || !Intrinsics.areEqual(BiometricStatusInteractorKt.topClass(activityTaskManager), "com.android.settings.biometrics.fingerprint.FingerprintSettings"))) {
                return authenticationReason;
            }
        }
        return AuthenticationReason.NotRunning.INSTANCE;
    }
}
