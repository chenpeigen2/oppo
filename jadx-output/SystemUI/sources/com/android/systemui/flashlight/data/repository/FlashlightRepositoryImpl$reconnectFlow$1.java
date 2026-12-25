package com.android.systemui.flashlight.data.repository;

import android.hardware.camera2.CameraManager;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class FlashlightRepositoryImpl$reconnectFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FlashlightRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashlightRepositoryImpl$reconnectFlow$1(FlashlightRepositoryImpl flashlightRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = flashlightRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlashlightRepositoryImpl$reconnectFlow$1 flashlightRepositoryImpl$reconnectFlow$1 = new FlashlightRepositoryImpl$reconnectFlow$1(this.this$0, continuation);
        flashlightRepositoryImpl$reconnectFlow$1.L$0 = obj;
        return flashlightRepositoryImpl$reconnectFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FlashlightRepositoryImpl$reconnectFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final FlashlightRepositoryImpl flashlightRepositoryImpl = this.this$0;
            CameraManager.TorchCallback torchCallback = new CameraManager.TorchCallback() { // from class: com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl$reconnectFlow$1$callbackFromSystem$1
                @Override // android.hardware.camera2.CameraManager.TorchCallback
                public final void onTorchModeChanged(String str, boolean z) {
                    BuildersKt.launch$default(flashlightRepositoryImpl.bgScope, null, null, new FlashlightRepositoryImpl$reconnectFlow$1$callbackFromSystem$1$onTorchModeChanged$1(flashlightRepositoryImpl, null), 3);
                }
            };
            producerScope.mo11133trySendJP2dKIU(FlashlightModel.Unavailable.Temporarily.NotFound.INSTANCE);
            this.this$0.cameraManager.registerTorchCallback(ExecutorsKt.asExecutor(this.this$0.bgDispatcher), torchCallback);
            FlashlightRepositoryImpl flashlightRepositoryImpl2 = this.this$0;
            FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0 = new FlashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0(i2);
            flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0.f$0 = flashlightRepositoryImpl2;
            flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0.f$1 = torchCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(torchCallback);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, flashlightRepositoryImpl$_state$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
