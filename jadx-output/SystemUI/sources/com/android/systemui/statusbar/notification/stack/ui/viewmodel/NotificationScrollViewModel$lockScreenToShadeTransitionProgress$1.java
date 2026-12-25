package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.compose.animation.scene.ObservableTransitionState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class NotificationScrollViewModel$lockScreenToShadeTransitionProgress$1 extends SuspendLambda implements Function3 {
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        NotificationScrollViewModel$lockScreenToShadeTransitionProgress$1 notificationScrollViewModel$lockScreenToShadeTransitionProgress$1 = new NotificationScrollViewModel$lockScreenToShadeTransitionProgress$1(3, (Continuation) obj3);
        notificationScrollViewModel$lockScreenToShadeTransitionProgress$1.F$0 = fFloatValue;
        notificationScrollViewModel$lockScreenToShadeTransitionProgress$1.L$0 = (ObservableTransitionState) obj2;
        return notificationScrollViewModel$lockScreenToShadeTransitionProgress$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            float r0 = r4.F$0
            java.lang.Object r1 = r4.L$0
            com.android.compose.animation.scene.ObservableTransitionState r1 = (com.android.compose.animation.scene.ObservableTransitionState) r1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r4.label
            r2 = 0
            if (r4 != 0) goto L4c
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r4 = r1 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
            r5 = 0
            if (r4 == 0) goto L18
        L16:
            r0 = r5
            goto L43
        L18:
            boolean r4 = r1 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition.ChangeScene
            if (r4 == 0) goto L27
            com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
            com.android.compose.animation.scene.SceneKey r2 = com.android.systemui.scene.shared.model.Scenes.Shade
            boolean r4 = r1.isTransitioning(r4, r2)
            if (r4 == 0) goto L16
            goto L43
        L27:
            boolean r4 = r1 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition
            if (r4 == 0) goto L48
            r4 = r1
            com.android.compose.animation.scene.ObservableTransitionState$Transition$OverlayTransition r4 = (com.android.compose.animation.scene.ObservableTransitionState.Transition.OverlayTransition) r4
            com.android.compose.animation.scene.SceneKey r4 = r4.getCurrentScene()
            com.android.compose.animation.scene.SceneKey r3 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r4 == 0) goto L16
            com.android.compose.animation.scene.OverlayKey r4 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade
            r3 = 1
            boolean r4 = com.android.compose.animation.scene.ObservableTransitionState.isTransitioning$default(r1, r2, r4, r3)
            if (r4 == 0) goto L16
        L43:
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r0)
            return r4
        L48:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r2
        L4c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$lockScreenToShadeTransitionProgress$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
