package com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel;

import com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TaskSwitcherNotificationViewModel$uiState$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TaskSwitcherNotificationViewModel$uiState$2 taskSwitcherNotificationViewModel$uiState$2 = new TaskSwitcherNotificationViewModel$uiState$2(3, (Continuation) obj3);
        taskSwitcherNotificationViewModel$uiState$2.L$0 = (FlowCollector) obj;
        taskSwitcherNotificationViewModel$uiState$2.L$1 = (TaskSwitcherNotificationUiState) obj2;
        return taskSwitcherNotificationViewModel$uiState$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r0.emit(r9, r8) != r2) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r8.L$1
            com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState r1 = (com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState) r1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r8.label
            r4 = 3
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L2c
            if (r3 == r6) goto L28
            if (r3 == r5) goto L24
            if (r3 != r4) goto L1d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7f
        L1d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L28:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3c
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.L$0 = r0
            r8.L$1 = r1
            r8.label = r6
            java.lang.Object r9 = r0.emit(r1, r8)
            if (r9 != r2) goto L3c
            goto L7e
        L3c:
            boolean r9 = r1 instanceof com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState.Showing
            if (r9 == 0) goto L7f
            com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel$Companion r9 = com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel.Companion
            long r6 = r9.m6125getNOTIFICATION_MAX_SHOW_DURATIONUwyO8pc()
            r8.L$0 = r0
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$1 = r9
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r6, r8)
            if (r9 != r2) goto L57
            goto L7e
        L57:
            com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel$Companion r9 = com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel.Companion
            long r5 = r9.m6125getNOTIFICATION_MAX_SHOW_DURATIONUwyO8pc()
            java.lang.String r9 = kotlin.time.Duration.m11105toStringimpl(r5)
            java.lang.String r3 = "Auto hiding notification after "
            java.lang.String r5 = "TaskSwitchNotifVM"
            androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0.m(r3, r9, r5)
            com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState$NotShowing r9 = com.android.systemui.mediaprojection.taskswitcher.ui.model.TaskSwitcherNotificationUiState.NotShowing.INSTANCE
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$1 = r1
            r8.label = r4
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r2) goto L7f
        L7e:
            return r2
        L7f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel$uiState$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
