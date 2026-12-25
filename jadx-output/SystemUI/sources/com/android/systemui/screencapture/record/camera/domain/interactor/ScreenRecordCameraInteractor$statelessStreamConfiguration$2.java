package com.android.systemui.screencapture.record.camera.domain.interactor;

import com.android.systemui.screencapture.record.camera.data.model.StreamConfiguration;
import com.android.systemui.screencapture.record.camera.data.repository.ScreenRecordCameraRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenRecordCameraInteractor$statelessStreamConfiguration$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenRecordCameraInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordCameraInteractor$statelessStreamConfiguration$2(ScreenRecordCameraInteractor screenRecordCameraInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = screenRecordCameraInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Boolean) obj).booleanValue();
        ScreenRecordCameraInteractor$statelessStreamConfiguration$2 screenRecordCameraInteractor$statelessStreamConfiguration$2 = new ScreenRecordCameraInteractor$statelessStreamConfiguration$2(this.this$0, (Continuation) obj3);
        screenRecordCameraInteractor$statelessStreamConfiguration$2.L$0 = (CameraDisplayParameters) obj2;
        return screenRecordCameraInteractor$statelessStreamConfiguration$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CameraDisplayParameters cameraDisplayParameters = (CameraDisplayParameters) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenRecordCameraRepository screenRecordCameraRepository = this.this$0.repository;
            String uniqueId = cameraDisplayParameters.getUniqueId();
            int rotation = cameraDisplayParameters.getRotation();
            this.L$0 = cameraDisplayParameters;
            this.label = 1;
            obj = screenRecordCameraRepository.prepareStream(uniqueId, rotation, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.logger.prepareCameraStream(cameraDisplayParameters.getUniqueId(), cameraDisplayParameters.getRotation(), (StreamConfiguration) obj);
        return obj;
    }
}
