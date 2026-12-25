package com.android.systemui.communal.domain.interactor;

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
/* loaded from: classes3.dex */
public final class CommunalTutorialInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ CommunalInteractor $communalInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalTutorialInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalTutorialInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, CommunalInteractor communalInteractor, CommunalTutorialInteractor communalTutorialInteractor) {
        super(3, continuation);
        this.$communalInteractor$inlined = communalInteractor;
        this.this$0 = communalTutorialInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalTutorialInteractor$special$$inlined$flatMapLatest$1 communalTutorialInteractor$special$$inlined$flatMapLatest$1 = new CommunalTutorialInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$communalInteractor$inlined, this.this$0);
        communalTutorialInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalTutorialInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalTutorialInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            if (iIntValue == 10) {
                flowFlowOf = FlowKt.flowOf((Object) null);
            } else {
                Flow flowIsCommunalShowing = this.$communalInteractor$inlined.isCommunalShowing();
                CommunalTutorialInteractor communalTutorialInteractor = this.this$0;
                CommunalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1 communalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1 = new CommunalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1();
                communalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowIsCommunalShowing;
                communalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1.this$0 = communalTutorialInteractor;
                communalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1.$tutorialSettingState$inlined = iIntValue;
                VarHandle.storeStoreFence();
                flowFlowOf = communalTutorialInteractor$tutorialStateToUpdate$lambda$1$$inlined$map$1;
            }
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
