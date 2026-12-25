package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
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
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor $deviceEntryFaceAuthInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerViewModel$special$$inlined$flatMapLatest$1(SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, Continuation continuation) {
        super(3, continuation);
        this.$deviceEntryFaceAuthInteractor$inlined = systemUIDeviceEntryFaceAuthInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerViewModel$special$$inlined$flatMapLatest$1 alternateBouncerViewModel$special$$inlined$flatMapLatest$1 = new AlternateBouncerViewModel$special$$inlined$flatMapLatest$1(this.$deviceEntryFaceAuthInteractor$inlined, (Continuation) obj3);
        alternateBouncerViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        alternateBouncerViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return alternateBouncerViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowEmptyFlow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow stateFlowIsLockedOut = this.$deviceEntryFaceAuthInteractor$inlined.isLockedOut();
                AlternateBouncerViewModel$special$$inlined$map$2 alternateBouncerViewModel$special$$inlined$map$2 = new AlternateBouncerViewModel$special$$inlined$map$2(1);
                alternateBouncerViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowIsLockedOut;
                VarHandle.storeStoreFence();
                AlternateBouncerViewModel$special$$inlined$map$2 alternateBouncerViewModel$special$$inlined$map$22 = new AlternateBouncerViewModel$special$$inlined$map$2(2);
                alternateBouncerViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = alternateBouncerViewModel$special$$inlined$map$2;
                VarHandle.storeStoreFence();
                flowEmptyFlow = alternateBouncerViewModel$special$$inlined$map$22;
            } else {
                flowEmptyFlow = FlowKt.emptyFlow();
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowEmptyFlow, this) == coroutine_suspended) {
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
