package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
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
/* loaded from: classes4.dex */
public final class LockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1 lockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1 = new LockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1(3, (Continuation) obj3);
        lockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        lockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return lockscreenNotificationsInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            boolean z = false;
            if (observableTransitionState instanceof ObservableTransitionState.Idle) {
                ObservableTransitionState.Idle idle = (ObservableTransitionState.Idle) observableTransitionState;
                if (LockscreenNotificationsInteractor.keyguardScenes.contains(idle.getCurrentScene()) && !idle.getCurrentOverlays().contains(Overlays.NotificationsShade)) {
                    z = true;
                }
                flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(z));
            } else if (observableTransitionState instanceof ObservableTransitionState.Transition.ChangeScene) {
                ObservableTransitionState.Transition.ChangeScene changeScene = (ObservableTransitionState.Transition.ChangeScene) observableTransitionState;
                boolean zContains = LockscreenNotificationsInteractor.keyguardScenes.contains(changeScene.getFromScene());
                boolean zContains2 = LockscreenNotificationsInteractor.keyguardScenes.contains(changeScene.getToScene());
                SceneKey fromScene = changeScene.getFromScene();
                SceneKey sceneKey = Scenes.Shade;
                boolean z2 = Intrinsics.areEqual(fromScene, sceneKey) || Intrinsics.areEqual(changeScene.getToScene(), sceneKey);
                if (zContains && Intrinsics.areEqual(changeScene.getToScene(), sceneKey)) {
                    flowFlowOf = FlowKt.combine(changeScene.isUserInputOngoing(), changeScene.getProgress(), new LockscreenNotificationsInteractor$isStackConstrained$1$1(3, null));
                } else {
                    if ((zContains || zContains2) && !z2) {
                        z = true;
                    }
                    flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(z));
                }
            } else {
                if (!(observableTransitionState instanceof ObservableTransitionState.Transition.OverlayTransition)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                ObservableTransitionState.Transition.OverlayTransition overlayTransition = (ObservableTransitionState.Transition.OverlayTransition) observableTransitionState;
                if (LockscreenNotificationsInteractor.keyguardScenes.contains(overlayTransition.getCurrentScene()) && !Intrinsics.areEqual(overlayTransition.getFromContent(), Overlays.NotificationsShade)) {
                    z = true;
                }
                flowFlowOf = FlowKt.flowOf(Boxing.boxBoolean(z));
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
