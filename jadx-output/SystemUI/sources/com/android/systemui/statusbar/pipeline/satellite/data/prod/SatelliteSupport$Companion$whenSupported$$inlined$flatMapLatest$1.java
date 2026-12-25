package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Flow $orElse$inlined;
    final /* synthetic */ Flow $retrySignal$inlined;
    final /* synthetic */ Function1 $supported$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1(Continuation continuation, Flow flow, Flow flow2, Function1 function1) {
        super(3, continuation);
        this.$retrySignal$inlined = flow;
        this.$orElse$inlined = flow2;
        this.$supported$inlined = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1 satelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1 = new SatelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1((Continuation) obj3, this.$retrySignal$inlined, this.$orElse$inlined, this.$supported$inlined);
        satelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        satelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1.L$1 = obj2;
        return satelliteSupport$Companion$whenSupported$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SatelliteSupport satelliteSupport = (SatelliteSupport) obj2;
            Flow flowTransformLatest = satelliteSupport instanceof SatelliteSupport.Supported ? FlowKt.transformLatest(this.$retrySignal$inlined, new SatelliteSupport$Companion$whenSupported$lambda$1$$inlined$flatMapLatest$1(null, this.$supported$inlined, satelliteSupport)) : this.$orElse$inlined;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowTransformLatest, this) == coroutine_suspended) {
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
