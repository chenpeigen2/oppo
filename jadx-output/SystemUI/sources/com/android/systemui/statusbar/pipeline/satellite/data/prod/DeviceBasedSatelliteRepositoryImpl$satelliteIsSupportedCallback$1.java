package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceBasedSatelliteRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1 deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1 = new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1(this.this$0, continuation);
        deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1.L$0 = obj;
        return deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = this.this$0;
            DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1 = new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1();
            deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1.this$0 = deviceBasedSatelliteRepositoryImpl;
            deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            try {
                DeviceBasedSatelliteRepositoryImpl.Companion.i$default(DeviceBasedSatelliteRepositoryImpl.Companion, this.this$0.logBuffer, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(7));
                this.this$0.satelliteManager.registerForSupportedStateChanged(ExecutorsKt.asExecutor(this.this$0.bgDispatcher), deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1);
                ref$BooleanRef.element = true;
            } catch (Exception e) {
                DeviceBasedSatelliteRepositoryImpl.Companion.access$e(DeviceBasedSatelliteRepositoryImpl.Companion, this.this$0.logBuffer, "error registering for supported state change", e);
            }
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl2 = this.this$0;
            DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0(1);
            deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
            deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0.f$1 = deviceBasedSatelliteRepositoryImpl2;
            deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0.f$2 = deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1);
            this.L$2 = SpillingKt.nullOutSpilledVariable(ref$BooleanRef);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceBasedSatelliteRepositoryImpl$connectionStateFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
