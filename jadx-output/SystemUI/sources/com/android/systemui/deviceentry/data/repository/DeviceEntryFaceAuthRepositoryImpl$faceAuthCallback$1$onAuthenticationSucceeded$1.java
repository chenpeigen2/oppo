package com.android.systemui.deviceentry.data.repository;

import android.hardware.face.FaceManager;
import android.os.SystemClock;
import com.android.systemui.deviceentry.shared.model.SuccessFaceAuthenticationStatus;
import com.oplusos.keyguard.utils.KgdLogUtil;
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
final class DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1$onAuthenticationSucceeded$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FaceManager.AuthenticationResult $result;
    int label;
    final /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1$onAuthenticationSucceeded$1(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, FaceManager.AuthenticationResult authenticationResult, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryFaceAuthRepositoryImpl;
        this.$result = authenticationResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1$onAuthenticationSucceeded$1(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1$onAuthenticationSucceeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        KgdLogUtil.i(DeviceEntryFaceAuthRepositoryImpl.TAG, "FaceManager, onAuthenticationSucceeded");
        this.this$0._isCurrentUserAuthenticated.setValue(Boxing.boxBoolean(true));
        this.this$0._authenticationStatus.setValue(new SuccessFaceAuthenticationStatus(this.$result, SystemClock.elapsedRealtime()));
        this.this$0.faceAuthLogger.faceAuthSuccess(this.$result);
        DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(this.this$0);
        return Unit.INSTANCE;
    }
}
