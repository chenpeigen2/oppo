package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class DeviceBasedSatelliteViewModelImpl$carrierText$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Context $context;
    final /* synthetic */ LogBuffer $logBuffer;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteViewModelImpl$carrierText$1(LogBuffer logBuffer, Context context, Continuation continuation) {
        super(3, continuation);
        this.$logBuffer = logBuffer;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DeviceBasedSatelliteViewModelImpl$carrierText$1 deviceBasedSatelliteViewModelImpl$carrierText$1 = new DeviceBasedSatelliteViewModelImpl$carrierText$1(this.$logBuffer, this.$context, (Continuation) obj3);
        deviceBasedSatelliteViewModelImpl$carrierText$1.Z$0 = zBooleanValue;
        deviceBasedSatelliteViewModelImpl$carrierText$1.L$0 = (SatelliteConnectionState) obj2;
        return deviceBasedSatelliteViewModelImpl$carrierText$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        SatelliteConnectionState satelliteConnectionState = (SatelliteConnectionState) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LogBuffer logBuffer = this.$logBuffer;
        LogLevel logLevel = LogLevel.INFO;
        DeviceBasedSatelliteViewModelImpl$carrierText$1$$ExternalSyntheticLambda0 deviceBasedSatelliteViewModelImpl$carrierText$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteViewModelImpl$carrierText$1$$ExternalSyntheticLambda0();
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("DeviceBasedSatelliteViewModel", logLevel, deviceBasedSatelliteViewModelImpl$carrierText$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(z);
            logMessageObtain.setStr1(satelliteConnectionState.name());
            logBuffer.commit(logMessageObtain);
        }
        if (!z) {
            return null;
        }
        int iOrdinal = satelliteConnectionState.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return this.$context.getString(R.string.satellite_emergency_only_carrier_text);
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return this.$context.getString(R.string.satellite_connected_carrier_text);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
