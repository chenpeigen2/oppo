package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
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
/* loaded from: classes3.dex */
public final class DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DozingToLockscreenTransitionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2(Continuation continuation, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel) {
        super(3, continuation);
        this.this$0 = dozingToLockscreenTransitionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2 dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2 = new DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0);
        dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel = this.this$0;
            Flow flowM6021sharedFlow74qcysc$default = zBooleanValue ? KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(dozingToLockscreenTransitionViewModel.transitionAnimation, 0L, DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1.INSTANCE$1, 0L, null, DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$2.INSTANCE$1, DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$2.INSTANCE$2, null, null, 205) : dozingToLockscreenTransitionViewModel.transitionAnimation.immediatelyTransitionTo(0.0f);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowM6021sharedFlow74qcysc$default, this) == coroutine_suspended) {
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
