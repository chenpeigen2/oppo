package com.android.systemui.camera.data.repository;

import android.os.UserHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserHandle $userHandle;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CameraAutoRotateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2(CameraAutoRotateRepositoryImpl cameraAutoRotateRepositoryImpl, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cameraAutoRotateRepositoryImpl;
        this.$userHandle = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2 cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2 = new CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2(this.this$0, this.$userHandle, continuation);
        cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2.L$0 = obj;
        return cameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CameraAutoRotateRepositoryImpl$isCameraAutoRotateSettingEnabled$1$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean boolBoxBoolean = Boxing.boxBoolean(CameraAutoRotateRepositoryImpl.access$isAutoRotateSettingEnabled(this.this$0, this.$userHandle.getIdentifier()));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
