package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.satellite.domain.interactor.DeviceBasedSatelliteInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ AirplaneModeInteractor $airplaneModeInteractor$inlined;
    final /* synthetic */ DeviceBasedSatelliteInteractor $interactor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceBasedSatelliteViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2(Continuation continuation, DeviceBasedSatelliteViewModelImpl deviceBasedSatelliteViewModelImpl, DeviceBasedSatelliteInteractor deviceBasedSatelliteInteractor, AirplaneModeInteractor airplaneModeInteractor) {
        super(3, continuation);
        this.this$0 = deviceBasedSatelliteViewModelImpl;
        this.$interactor$inlined = deviceBasedSatelliteInteractor;
        this.$airplaneModeInteractor$inlined = airplaneModeInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2 deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2 = new DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0, this.$interactor$inlined, this.$airplaneModeInteractor$inlined);
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowFlowOf = !((Boolean) obj2).booleanValue() ? FlowKt.flowOf(Boxing.boxBoolean(false)) : FlowKt.combine(this.this$0.shouldShowIconForOosAfterHysteresis, this.$interactor$inlined.isAnyConnectionNtn(), this.$interactor$inlined.getConnectionState(), this.$interactor$inlined.isWifiActive(), this.$airplaneModeInteractor$inlined.isAirplaneMode(), new DeviceBasedSatelliteViewModelImpl$showIcon$1$1(null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
