package com.android.systemui.screencapture.record.camera.domain.interactor;

import com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository;
import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenRecordCameraInteractor$canTap$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ ScreenRecordCameraInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordCameraInteractor$canTap$1(ScreenRecordCameraInteractor screenRecordCameraInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = screenRecordCameraInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ScreenRecordCameraInteractor$canTap$1 screenRecordCameraInteractor$canTap$1 = new ScreenRecordCameraInteractor$canTap$1(this.this$0, (Continuation) obj3);
        screenRecordCameraInteractor$canTap$1.Z$0 = zBooleanValue;
        screenRecordCameraInteractor$canTap$1.L$0 = (ScreenRecordingStatus) obj2;
        return screenRecordCameraInteractor$canTap$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!screenRecordingStatus.isRecording() && z) {
                ScreenRecordCameraRepository screenRecordCameraRepository = this.this$0.repository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(screenRecordingStatus);
                this.Z$0 = z;
                this.label = 1;
                obj = screenRecordCameraRepository.isOnTapSupported(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean z2 = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(z2);
    }
}
