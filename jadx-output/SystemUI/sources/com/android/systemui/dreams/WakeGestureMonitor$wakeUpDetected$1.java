package com.android.systemui.dreams;

import android.hardware.Sensor;
import com.android.systemui.util.kotlin.AsyncSensorManagerExtKt;
import com.android.systemui.util.sensors.AsyncSensorManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class WakeGestureMonitor$wakeUpDetected$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WakeGestureMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WakeGestureMonitor$wakeUpDetected$1(WakeGestureMonitor wakeGestureMonitor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = wakeGestureMonitor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WakeGestureMonitor$wakeUpDetected$1 wakeGestureMonitor$wakeUpDetected$1 = new WakeGestureMonitor$wakeUpDetected$1(this.this$0, continuation);
        wakeGestureMonitor$wakeUpDetected$1.Z$0 = ((Boolean) obj).booleanValue();
        return wakeGestureMonitor$wakeUpDetected$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((WakeGestureMonitor$wakeUpDetected$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        if (!z || this.this$0.getPickupSensor() == null) {
            return FlowKt.emptyFlow();
        }
        AsyncSensorManager asyncSensorManager = this.this$0.asyncSensorManager;
        Sensor pickupSensor = this.this$0.getPickupSensor();
        pickupSensor.getClass();
        return AsyncSensorManagerExtKt.observeTriggerSensor(asyncSensorManager, pickupSensor);
    }
}
