package com.android.systemui.deviceentry.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryFaceAuthRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3 deviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3 = new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3(this.this$0, continuation);
        deviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3.Z$0 = ((Boolean) obj).booleanValue();
        return deviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            DeviceEntryFaceAuthRepositoryImpl.access$clearPendingAuthRequest(this.this$0, "Resetting auth status");
            this.this$0._isCurrentUserAuthenticated.setValue(Boxing.boxBoolean(false));
            DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = this.this$0;
            deviceEntryFaceAuthRepositoryImpl.retryCount = 0;
            Job job = deviceEntryFaceAuthRepositoryImpl.halErrorRetryJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
        }
        return Unit.INSTANCE;
    }
}
