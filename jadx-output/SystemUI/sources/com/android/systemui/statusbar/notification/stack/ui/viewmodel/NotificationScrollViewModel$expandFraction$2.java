package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Overlays;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class NotificationScrollViewModel$expandFraction$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationScrollViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationScrollViewModel$expandFraction$2(NotificationScrollViewModel notificationScrollViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationScrollViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationScrollViewModel$expandFraction$2 notificationScrollViewModel$expandFraction$2 = new NotificationScrollViewModel$expandFraction$2(this.this$0, continuation);
        notificationScrollViewModel$expandFraction$2.L$0 = obj;
        return notificationScrollViewModel$expandFraction$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationScrollViewModel$expandFraction$2) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair = (Pair) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ObservableTransitionState observableTransitionState = (ObservableTransitionState) pair.component1();
        Set set = (Set) pair.component2();
        if (observableTransitionState instanceof ObservableTransitionState.Idle) {
            NotificationScrollViewModel notificationScrollViewModel = this.this$0;
            SceneKey currentScene = ((ObservableTransitionState.Idle) observableTransitionState).getCurrentScene();
            notificationScrollViewModel.getClass();
            return FlowKt.flowOf(Boxing.boxFloat((NotificationScrollViewModel.showsNotifications(currentScene) || set.contains(Overlays.NotificationsShade)) ? 1.0f : 0.0f));
        }
        if (observableTransitionState instanceof ObservableTransitionState.Transition.ChangeScene) {
            return NotificationScrollViewModel.access$expandFractionDuringSceneChange(this.this$0, (ObservableTransitionState.Transition.ChangeScene) observableTransitionState);
        }
        if (observableTransitionState instanceof ObservableTransitionState.Transition.OverlayTransition) {
            return NotificationScrollViewModel.access$expandFractionDuringOverlayTransition(this.this$0, (ObservableTransitionState.Transition) observableTransitionState, ((ObservableTransitionState.Transition.OverlayTransition) observableTransitionState).getCurrentScene(), set);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
