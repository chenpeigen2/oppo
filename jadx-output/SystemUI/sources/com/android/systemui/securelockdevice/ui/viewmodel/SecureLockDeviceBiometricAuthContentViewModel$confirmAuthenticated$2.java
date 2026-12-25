package com.android.systemui.securelockdevice.ui.viewmodel;

import android.util.Log;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        PromptAuthState promptAuthState = (PromptAuthState) this.this$0._isAuthenticated.getValue();
        if (!promptAuthState.isAuthenticated) {
            Log.w(SecureLockDeviceBiometricAuthContentViewModel.TAG, "Cannot confirm authenticated when not authenticated");
            return Unit.INSTANCE;
        }
        this.this$0.secureLockDeviceInteractor.suppressBouncerMessages();
        this.this$0._isAuthenticated.setValue(promptAuthState.asExplicitlyConfirmed());
        this.this$0.bouncerHapticPlayer.playAuthenticationFeedback(true);
        this.this$0._showingError.setValue(Boxing.boxBoolean(false));
        Job job = this.this$0.displayErrorJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.this$0.displayErrorJob = null;
        return Unit.INSTANCE;
    }
}
