package com.android.systemui.notifications.ui.composable;

import android.view.View;
import androidx.compose.runtime.State;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationsKt$ScrollingNotificationPanel$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ View $composeViewRoot;
    final /* synthetic */ State $isScrollInProgress$delegate;
    final /* synthetic */ InteractionJankMonitor $jankMonitor;
    final /* synthetic */ NotificationsPlaceholderViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsKt$ScrollingNotificationPanel$2$1(InteractionJankMonitor interactionJankMonitor, View view, NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, State state, Continuation continuation) {
        super(2, continuation);
        this.$jankMonitor = interactionJankMonitor;
        this.$composeViewRoot = view;
        this.$viewModel = notificationsPlaceholderViewModel;
        this.$isScrollInProgress$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationsKt$ScrollingNotificationPanel$2$1(this.$jankMonitor, this.$composeViewRoot, this.$viewModel, this.$isScrollInProgress$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationsKt$ScrollingNotificationPanel$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        State state = this.$isScrollInProgress$delegate;
        int i = NotificationsKt.$r8$clinit;
        if (((Boolean) state.getValue()).booleanValue()) {
            this.$jankMonitor.begin(this.$composeViewRoot, 2);
            this.$viewModel.getClass();
        } else {
            this.$viewModel.getClass();
            Boxing.boxBoolean(this.$jankMonitor.end(2));
        }
        return Unit.INSTANCE;
    }
}
