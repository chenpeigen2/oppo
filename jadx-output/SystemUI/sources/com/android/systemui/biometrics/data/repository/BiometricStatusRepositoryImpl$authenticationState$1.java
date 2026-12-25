package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.AuthenticationStateListener;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.events.AuthenticationAcquiredInfo;
import android.hardware.biometrics.events.AuthenticationErrorInfo;
import android.hardware.biometrics.events.AuthenticationFailedInfo;
import android.hardware.biometrics.events.AuthenticationHelpInfo;
import android.hardware.biometrics.events.AuthenticationStartedInfo;
import android.hardware.biometrics.events.AuthenticationStoppedInfo;
import android.hardware.biometrics.events.AuthenticationSucceededInfo;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.biometrics.shared.model.AuthenticationState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class BiometricStatusRepositoryImpl$authenticationState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricStatusRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricStatusRepositoryImpl$authenticationState$1(BiometricStatusRepositoryImpl biometricStatusRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = biometricStatusRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricStatusRepositoryImpl$authenticationState$1 biometricStatusRepositoryImpl$authenticationState$1 = new BiometricStatusRepositoryImpl$authenticationState$1(this.this$0, continuation);
        biometricStatusRepositoryImpl$authenticationState$1.L$0 = obj;
        return biometricStatusRepositoryImpl$authenticationState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BiometricStatusRepositoryImpl$authenticationState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 = new BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0();
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            AuthenticationStateListener authenticationStateListener = new AuthenticationStateListener.Stub() { // from class: com.android.systemui.biometrics.data.repository.BiometricStatusRepositoryImpl$authenticationState$1$authenticationStateListener$1
                public void onAuthenticationAcquired(AuthenticationAcquiredInfo authenticationAcquiredInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Acquired(authenticationAcquiredInfo.getBiometricSourceType(), BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationAcquiredInfo.getRequestReason()), authenticationAcquiredInfo.getAcquiredInfo()));
                }

                public void onAuthenticationError(AuthenticationErrorInfo authenticationErrorInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Error(authenticationErrorInfo.getBiometricSourceType(), authenticationErrorInfo.getErrString(), authenticationErrorInfo.getErrCode(), BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationErrorInfo.getRequestReason())));
                }

                public void onAuthenticationFailed(AuthenticationFailedInfo authenticationFailedInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Failed(authenticationFailedInfo.getBiometricSourceType(), BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationFailedInfo.getRequestReason()), authenticationFailedInfo.getUserId()));
                }

                public void onAuthenticationHelp(AuthenticationHelpInfo authenticationHelpInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Help(authenticationHelpInfo.getBiometricSourceType(), authenticationHelpInfo.getHelpString(), authenticationHelpInfo.getHelpCode(), BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationHelpInfo.getRequestReason())));
                }

                public void onAuthenticationStarted(AuthenticationStartedInfo authenticationStartedInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Started(authenticationStartedInfo.getBiometricSourceType(), BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationStartedInfo.getRequestReason())));
                }

                public void onAuthenticationStopped(AuthenticationStoppedInfo authenticationStoppedInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Stopped(authenticationStoppedInfo.getBiometricSourceType(), AuthenticationReason.NotRunning.INSTANCE));
                }

                public void onAuthenticationSucceeded(AuthenticationSucceededInfo authenticationSucceededInfo) {
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Succeeded(authenticationSucceededInfo.getBiometricSourceType(), authenticationSucceededInfo.isIsStrongBiometric(), BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationSucceededInfo.getRequestReason()), authenticationSucceededInfo.getUserId()));
                }
            };
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(new AuthenticationState.Idle(null, AuthenticationReason.NotRunning.INSTANCE));
            BiometricManager biometricManager = this.this$0.biometricManager;
            if (biometricManager != null) {
                biometricManager.registerAuthenticationStateListener(authenticationStateListener);
            }
            BiometricStatusRepositoryImpl biometricStatusRepositoryImpl = this.this$0;
            BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1 = new BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1();
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1.f$0 = biometricStatusRepositoryImpl;
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1.f$1 = authenticationStateListener;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0);
            this.L$2 = SpillingKt.nullOutSpilledVariable(authenticationStateListener);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
