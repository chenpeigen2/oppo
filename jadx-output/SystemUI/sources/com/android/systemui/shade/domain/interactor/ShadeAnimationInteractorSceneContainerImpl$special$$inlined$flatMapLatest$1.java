package com.android.systemui.shade.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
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
public final class ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1 shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1 = new ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1(3, (Continuation) obj3);
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
                flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(false));
            } else {
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ObservableTransitionState.Transition transition = (ObservableTransitionState.Transition) observableTransitionState;
                ContentKey fromContent = transition.getFromContent();
                SceneKey sceneKey = Scenes.Shade;
                if ((!Intrinsics.areEqual(fromContent, sceneKey) || Intrinsics.areEqual(transition.getToContent(), Scenes.QuickSettings)) && (!Intrinsics.areEqual(transition.getFromContent(), Scenes.QuickSettings) || Intrinsics.areEqual(transition.getToContent(), sceneKey))) {
                    flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(false));
                } else {
                    Flow flowIsUserInputOngoing = transition.isUserInputOngoing();
                    ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1 shadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1 = new ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1(0);
                    shadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowIsUserInputOngoing;
                    VarHandle.storeStoreFence();
                    flowFlowOf = shadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1;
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
