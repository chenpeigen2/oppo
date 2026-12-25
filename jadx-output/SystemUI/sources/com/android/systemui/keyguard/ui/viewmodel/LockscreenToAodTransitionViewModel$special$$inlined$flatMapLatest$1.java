package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LockscreenToAodTransitionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel) {
        super(3, continuation);
        this.this$0 = lockscreenToAodTransitionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1 lockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1 = new LockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        lockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        lockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return lockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowM6022sharedFlowWithShade74qcysc$default;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel = this.this$0;
            if (zBooleanValue) {
                KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = lockscreenToAodTransitionViewModel.transitionAnimation;
                Duration.Companion companion = Duration.Companion;
                flowM6022sharedFlowWithShade74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder, DurationKt.toDuration(300, DurationUnit.MILLISECONDS), LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1.INSTANCE, null, LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$2.INSTANCE, LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$2.INSTANCE$1, 204);
            } else {
                KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder2 = lockscreenToAodTransitionViewModel.transitionAnimation;
                Duration.Companion companion2 = Duration.Companion;
                flowM6022sharedFlowWithShade74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6022sharedFlowWithShade74qcysc$default(flowBuilder2, DurationKt.toDuration(200, DurationUnit.MILLISECONDS), LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$1.INSTANCE$1, null, LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$2.INSTANCE$2, LockscreenToAodTransitionViewModel$deviceEntryParentViewAlpha$1$2.INSTANCE$3, 204);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowM6022sharedFlowWithShade74qcysc$default, this) == coroutine_suspended) {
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
