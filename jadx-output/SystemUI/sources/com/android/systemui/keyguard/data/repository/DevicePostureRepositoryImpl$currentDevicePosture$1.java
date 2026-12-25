package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DevicePostureRepositoryImpl$currentDevicePosture$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DevicePostureRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePostureRepositoryImpl$currentDevicePosture$1(DevicePostureRepositoryImpl devicePostureRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = devicePostureRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DevicePostureRepositoryImpl$currentDevicePosture$1 devicePostureRepositoryImpl$currentDevicePosture$1 = new DevicePostureRepositoryImpl$currentDevicePosture$1(this.this$0, continuation);
        devicePostureRepositoryImpl$currentDevicePosture$1.L$0 = obj;
        return devicePostureRepositoryImpl$currentDevicePosture$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DevicePostureRepositoryImpl$currentDevicePosture$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 = new DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0();
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1 devicePostureRepositoryImpl$currentDevicePosture$1$callback$1 = new DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1();
            devicePostureRepositoryImpl$currentDevicePosture$1$callback$1.$sendPostureUpdate = devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            ((DevicePostureControllerImpl) this.this$0.postureController).addCallback(devicePostureRepositoryImpl$currentDevicePosture$1$callback$1);
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0.invoke(Boxing.boxInt(this.this$0.postureController.getDevicePosture()));
            DevicePostureRepositoryImpl devicePostureRepositoryImpl = this.this$0;
            DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1 devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1 = new DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1();
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1.f$0 = devicePostureRepositoryImpl;
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1.f$1 = devicePostureRepositoryImpl$currentDevicePosture$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0);
            this.L$2 = SpillingKt.nullOutSpilledVariable(devicePostureRepositoryImpl$currentDevicePosture$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
