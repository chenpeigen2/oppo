package com.android.systemui.statusbar.pipeline.satellite.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1 extends SuspendLambda implements Function3 {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ DeviceBasedSatelliteInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1(DeviceBasedSatelliteInteractor deviceBasedSatelliteInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = deviceBasedSatelliteInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1 deviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1 = new DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1(this.this$0, (Continuation) obj3);
        deviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1.Z$0 = zBooleanValue;
        deviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1.Z$1 = zBooleanValue2;
        return deviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.this$0.logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1$$ExternalSyntheticLambda0 deviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain(DeviceBasedSatelliteInteractor.TAG, logLevel, deviceBasedSatelliteInteractor$areAllConnectionsOutOfService$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(z);
            logMessageObtain.setBool2(z2);
            logBuffer.commit(logMessageObtain);
        }
        return Boxing.boxBoolean(z && !z2);
    }
}
