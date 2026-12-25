package com.android.systemui.scene.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
public final class SceneInteractor$transitionProgress$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ContentKey $content$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneInteractor$transitionProgress$$inlined$flatMapLatest$1(Continuation continuation, ContentKey contentKey) {
        super(3, continuation);
        this.$content$inlined = contentKey;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SceneInteractor$transitionProgress$$inlined$flatMapLatest$1 sceneInteractor$transitionProgress$$inlined$flatMapLatest$1 = new SceneInteractor$transitionProgress$$inlined$flatMapLatest$1((Continuation) obj3, this.$content$inlined);
        sceneInteractor$transitionProgress$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        sceneInteractor$transitionProgress$$inlined$flatMapLatest$1.L$1 = obj2;
        return sceneInteractor$transitionProgress$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
                ObservableTransitionState.Idle idle = (ObservableTransitionState.Idle) observableTransitionState;
                flowFlowOf = FlowKt.flowOf(Boxing.boxFloat((Intrinsics.areEqual(idle.getCurrentScene(), this.$content$inlined) || CollectionsKt___CollectionsKt.contains(idle.getCurrentOverlays(), this.$content$inlined)) ? 1.0f : 0.0f));
            } else {
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
                if (Intrinsics.areEqual(transition.getToContent(), this.$content$inlined)) {
                    flowFlowOf = transition.getProgress();
                } else if (Intrinsics.areEqual(transition.getFromContent(), this.$content$inlined)) {
                    Flow progress = transition.getProgress();
                    SceneInteractor$transitionProgress$lambda$7$$inlined$map$1 sceneInteractor$transitionProgress$lambda$7$$inlined$map$1 = new SceneInteractor$transitionProgress$lambda$7$$inlined$map$1(0);
                    sceneInteractor$transitionProgress$lambda$7$$inlined$map$1.$this_unsafeTransform$inlined = progress;
                    VarHandle.storeStoreFence();
                    flowFlowOf = sceneInteractor$transitionProgress$lambda$7$$inlined$map$1;
                } else {
                    flowFlowOf = FlowKt.flowOf(Boxing.boxFloat(0.0f));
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
