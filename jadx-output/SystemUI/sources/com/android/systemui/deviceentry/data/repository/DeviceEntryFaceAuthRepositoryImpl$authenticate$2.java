package com.android.systemui.deviceentry.data.repository;

import android.hardware.biometrics.CryptoObject;
import android.hardware.face.FaceManager;
import android.os.CancellationSignal;
import android.os.Handler;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.shared.model.SysUiFaceAuthenticateOptions;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceEntryFaceAuthRepositoryImpl$authenticate$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ FaceAuthUiEvent $uiEvent;
    int label;
    final /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthRepositoryImpl$authenticate$2(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryFaceAuthRepositoryImpl;
        this.$uiEvent = faceAuthUiEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceEntryFaceAuthRepositoryImpl$authenticate$2(this.this$0, this.$uiEvent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFaceAuthRepositoryImpl$authenticate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.authCancellationSignal = new CancellationSignal();
            this.this$0._isAuthRunning.setValue(Boxing.boxBoolean(true));
            this.this$0.uiEventsLogger.logWithInstanceIdAndPosition(this.$uiEvent, 0, (String) null, this.this$0.getKeyguardSessionId(), this.$uiEvent.getExtraInfo());
            this.this$0.faceAuthLogger.authenticating(this.$uiEvent);
            OplusBiometricAuthControllerEx oplusBiometricAuthController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController();
            FaceAuthUiEvent faceAuthUiEvent = this.$uiEvent;
            this.label = 1;
            if (oplusBiometricAuthController.faceAuthStart(faceAuthUiEvent, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        FaceManager faceManager = this.this$0.faceManager;
        if (faceManager == null) {
            return null;
        }
        CancellationSignal cancellationSignal = this.this$0.authCancellationSignal;
        DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1 deviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1 = this.this$0.faceAuthCallback;
        int currentUserId = this.this$0.getCurrentUserId();
        FaceAuthUiEvent faceAuthUiEvent2 = this.$uiEvent;
        faceManager.authenticate((CryptoObject) null, cancellationSignal, deviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1, (Handler) null, new SysUiFaceAuthenticateOptions(currentUserId, faceAuthUiEvent2, faceAuthUiEvent2.getExtraInfo()).toFaceAuthenticateOptions());
        return Unit.INSTANCE;
    }
}
