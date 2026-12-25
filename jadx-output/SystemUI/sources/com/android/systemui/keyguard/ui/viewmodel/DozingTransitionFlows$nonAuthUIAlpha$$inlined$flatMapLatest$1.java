package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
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
/* loaded from: classes.dex */
public final class DozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ boolean $useDelay$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DozingTransitionFlows this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1(Continuation continuation, DozingTransitionFlows dozingTransitionFlows, boolean z) {
        super(3, continuation);
        this.this$0 = dozingTransitionFlows;
        this.$useDelay$inlined = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1 dozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1 = new DozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$useDelay$inlined);
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        dozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1.L$1 = obj2;
        return dozingTransitionFlows$nonAuthUIAlpha$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            if (((TransitionStep) obj2).getTo() == KeyguardState.DOZING) {
                StateFlow dozeTransitionModel = this.this$0.keyguardInteractor.getDozeTransitionModel();
                DozingTransitionFlows dozingTransitionFlows = this.this$0;
                DozingTransitionFlows$nonAuthUIAlpha$lambda$5$$inlined$map$1 dozingTransitionFlows$nonAuthUIAlpha$lambda$5$$inlined$map$1 = new DozingTransitionFlows$nonAuthUIAlpha$lambda$5$$inlined$map$1(0);
                dozingTransitionFlows$nonAuthUIAlpha$lambda$5$$inlined$map$1.$this_unsafeTransform$inlined = dozeTransitionModel;
                dozingTransitionFlows$nonAuthUIAlpha$lambda$5$$inlined$map$1.this$0 = dozingTransitionFlows;
                VarHandle.storeStoreFence();
                flowEmptyFlow = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(dozingTransitionFlows$nonAuthUIAlpha$lambda$5$$inlined$map$1));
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
