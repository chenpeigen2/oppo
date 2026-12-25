package com.android.systemui.keyguard.data.repository;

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
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StrongAuthTracker$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StrongAuthTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrongAuthTracker$special$$inlined$flatMapLatest$2(Continuation continuation, StrongAuthTracker strongAuthTracker) {
        super(3, continuation);
        this.this$0 = strongAuthTracker;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StrongAuthTracker$special$$inlined$flatMapLatest$2 strongAuthTracker$special$$inlined$flatMapLatest$2 = new StrongAuthTracker$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0);
        strongAuthTracker$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        strongAuthTracker$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return strongAuthTracker$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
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
            MutableStateFlow mutableStateFlow = this.this$0._nonStrongBiometricAllowed;
            StrongAuthTracker$isNonStrongBiometricAllowed$lambda$6$$inlined$filter$1 strongAuthTracker$isNonStrongBiometricAllowed$lambda$6$$inlined$filter$1 = new StrongAuthTracker$isNonStrongBiometricAllowed$lambda$6$$inlined$filter$1();
            strongAuthTracker$isNonStrongBiometricAllowed$lambda$6$$inlined$filter$1.$this_unsafeTransform$inlined = mutableStateFlow;
            strongAuthTracker$isNonStrongBiometricAllowed$lambda$6$$inlined$filter$1.$userId$inlined = iIntValue;
            VarHandle.storeStoreFence();
            StrongAuthTracker$special$$inlined$map$1 strongAuthTracker$special$$inlined$map$1 = new StrongAuthTracker$special$$inlined$map$1(1);
            strongAuthTracker$special$$inlined$map$1.$this_unsafeTransform$inlined = strongAuthTracker$isNonStrongBiometricAllowed$lambda$6$$inlined$filter$1;
            VarHandle.storeStoreFence();
            Flow flowOnStart = FlowKt.onStart(FlowKt.onEach(strongAuthTracker$special$$inlined$map$1, new StrongAuthTracker$isNonStrongBiometricAllowed$1$3(2, null)), new StrongAuthTracker$isNonStrongBiometricAllowed$1$4(iIntValue, this.this$0, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnStart, this) == coroutine_suspended) {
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
