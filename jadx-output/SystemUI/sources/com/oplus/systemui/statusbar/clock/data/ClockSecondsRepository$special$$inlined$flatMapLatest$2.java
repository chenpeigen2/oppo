package com.oplus.systemui.statusbar.clock.data;

import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockSecondsRepository$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ClockSecondsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClockSecondsRepository$special$$inlined$flatMapLatest$2(Continuation continuation, ClockSecondsRepository clockSecondsRepository) {
        super(3, continuation);
        this.this$0 = clockSecondsRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ClockSecondsRepository$special$$inlined$flatMapLatest$2 clockSecondsRepository$special$$inlined$flatMapLatest$2 = new ClockSecondsRepository$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0);
        clockSecondsRepository$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        clockSecondsRepository$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return clockSecondsRepository$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.this$0.secureSettings, iIntValue, ClockInteractor.CLOCK_SECONDS_TUNER_KEY), new ClockSecondsRepository$legacyClockSeconds$1$1(2, null));
            ClockSecondsRepository clockSecondsRepository = this.this$0;
            ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1 clockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1 = new ClockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1(0);
            clockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
            clockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.this$0 = clockSecondsRepository;
            clockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1.$userId$inlined = iIntValue;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, clockSecondsRepository$legacyClockSeconds$lambda$4$$inlined$map$1, this) == coroutine_suspended) {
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
