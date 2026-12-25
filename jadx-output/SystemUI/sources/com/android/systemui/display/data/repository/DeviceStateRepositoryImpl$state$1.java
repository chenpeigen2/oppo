package com.android.systemui.display.data.repository;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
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
final class DeviceStateRepositoryImpl$state$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $executor;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceStateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceStateRepositoryImpl$state$1(DeviceStateRepositoryImpl deviceStateRepositoryImpl, Executor executor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceStateRepositoryImpl;
        this.$executor = executor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceStateRepositoryImpl$state$1 deviceStateRepositoryImpl$state$1 = new DeviceStateRepositoryImpl$state$1(this.this$0, this.$executor, continuation);
        deviceStateRepositoryImpl$state$1.L$0 = obj;
        return deviceStateRepositoryImpl$state$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceStateRepositoryImpl$state$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceStateRepositoryImpl deviceStateRepositoryImpl = this.this$0;
            DeviceStateRepositoryImpl$state$1$callback$1 deviceStateRepositoryImpl$state$1$callback$1 = new DeviceStateRepositoryImpl$state$1$callback$1();
            deviceStateRepositoryImpl$state$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            deviceStateRepositoryImpl$state$1$callback$1.this$0 = deviceStateRepositoryImpl;
            VarHandle.storeStoreFence();
            deviceStateRepositoryImpl.getDeviceStateManager().registerCallback(this.$executor, deviceStateRepositoryImpl$state$1$callback$1);
            DeviceStateRepositoryImpl deviceStateRepositoryImpl2 = this.this$0;
            DeviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0 deviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0 = new DeviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0();
            deviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0.f$0 = deviceStateRepositoryImpl2;
            deviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0.f$1 = deviceStateRepositoryImpl$state$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deviceStateRepositoryImpl$state$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceStateRepositoryImpl$state$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
