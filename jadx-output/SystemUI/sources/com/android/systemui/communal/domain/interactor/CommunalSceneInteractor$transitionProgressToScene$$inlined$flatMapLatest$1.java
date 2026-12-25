package com.android.systemui.communal.domain.interactor;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.communal.domain.model.CommunalTransitionProgressModel$Idle;
import com.android.systemui.communal.domain.model.CommunalTransitionProgressModel$OtherTransition;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SceneKey $targetScene$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1(SceneKey sceneKey, Continuation continuation) {
        super(3, continuation);
        this.$targetScene$inlined = sceneKey;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1 communalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1 = new CommunalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1(this.$targetScene$inlined, (Continuation) obj3);
        communalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalSceneInteractor$transitionProgressToScene$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            ObservableTransitionState observableTransitionState = (ObservableTransitionState) obj2;
            if (observableTransitionState instanceof ObservableTransitionState.Idle) {
                flowFlowOf = FlowKt.flowOf(new CommunalTransitionProgressModel$Idle(((ObservableTransitionState.Idle) observableTransitionState).getCurrentScene()));
            } else {
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
                if (Intrinsics.areEqual(transition.getToContent(), this.$targetScene$inlined)) {
                    Flow progress = transition.getProgress();
                    CommunalSceneInteractor$special$$inlined$map$3 communalSceneInteractor$special$$inlined$map$3 = new CommunalSceneInteractor$special$$inlined$map$3(1);
                    communalSceneInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = progress;
                    VarHandle.storeStoreFence();
                    flowFlowOf = communalSceneInteractor$special$$inlined$map$3;
                } else {
                    flowFlowOf = FlowKt.flowOf(CommunalTransitionProgressModel$OtherTransition.INSTANCE);
                }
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
