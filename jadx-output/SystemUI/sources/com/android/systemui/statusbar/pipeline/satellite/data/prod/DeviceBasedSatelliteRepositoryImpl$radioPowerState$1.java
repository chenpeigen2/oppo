package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.telephony.TelephonyManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class DeviceBasedSatelliteRepositoryImpl$radioPowerState$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TelephonyManager $telephonyManager;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteRepositoryImpl$radioPowerState$1(TelephonyManager telephonyManager, DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$telephonyManager = telephonyManager;
        this.this$0 = deviceBasedSatelliteRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceBasedSatelliteRepositoryImpl$radioPowerState$1 deviceBasedSatelliteRepositoryImpl$radioPowerState$1 = new DeviceBasedSatelliteRepositoryImpl$radioPowerState$1(this.$telephonyManager, this.this$0, continuation);
        deviceBasedSatelliteRepositoryImpl$radioPowerState$1.L$0 = obj;
        return deviceBasedSatelliteRepositoryImpl$radioPowerState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceBasedSatelliteRepositoryImpl$radioPowerState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1 deviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1 = new DeviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1(producerScope);
            this.$telephonyManager.registerTelephonyCallback(ExecutorsKt.asExecutor(this.this$0.bgDispatcher), deviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1);
            TelephonyManager telephonyManager = this.$telephonyManager;
            DeviceBasedSatelliteRepositoryImpl$radioPowerState$1$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$radioPowerState$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$radioPowerState$1$$ExternalSyntheticLambda0();
            deviceBasedSatelliteRepositoryImpl$radioPowerState$1$$ExternalSyntheticLambda0.f$0 = telephonyManager;
            deviceBasedSatelliteRepositoryImpl$radioPowerState$1$$ExternalSyntheticLambda0.f$1 = deviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deviceBasedSatelliteRepositoryImpl$radioPowerState$1$cb$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceBasedSatelliteRepositoryImpl$radioPowerState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
