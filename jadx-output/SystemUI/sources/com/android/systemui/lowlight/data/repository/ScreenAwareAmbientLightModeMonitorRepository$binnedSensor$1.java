package com.android.systemui.lowlight.data.repository;

import android.hardware.Sensor;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.lowlight.AmbientLightModeMonitor;
import com.android.systemui.lowlight.shared.model.LightSensor;
import java.util.Optional;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenAwareAmbientLightModeMonitorRepository$binnedSensor$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AmbientLightModeMonitor.DebounceAlgorithm $algorithm;
    final /* synthetic */ Optional<Sensor>[] $lightSensorOptional;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAwareAmbientLightModeMonitorRepository$binnedSensor$1(Optional[] optionalArr, AmbientLightModeMonitor.DebounceAlgorithm debounceAlgorithm, Continuation continuation) {
        super(2, continuation);
        this.$lightSensorOptional = optionalArr;
        this.$algorithm = debounceAlgorithm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenAwareAmbientLightModeMonitorRepository$binnedSensor$1 screenAwareAmbientLightModeMonitorRepository$binnedSensor$1 = new ScreenAwareAmbientLightModeMonitorRepository$binnedSensor$1(this.$lightSensorOptional, this.$algorithm, continuation);
        screenAwareAmbientLightModeMonitorRepository$binnedSensor$1.L$0 = obj;
        return screenAwareAmbientLightModeMonitorRepository$binnedSensor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenAwareAmbientLightModeMonitorRepository$binnedSensor$1) create((DevicePosture) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        DevicePosture devicePosture = (DevicePosture) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = devicePosture.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                i = 2;
                if (iOrdinal != 2) {
                    i = 3;
                    if (iOrdinal != 3) {
                        i = 4;
                        if (iOrdinal != 4) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                    }
                }
            }
        } else {
            i = 0;
        }
        Optional<Sensor>[] optionalArr = this.$lightSensorOptional;
        if (i >= optionalArr.length) {
            return null;
        }
        Optional<Sensor> optional = optionalArr[i];
        return LightSensor.Companion.from(optional.isPresent() ? optional.get() : null, this.$algorithm);
    }
}
