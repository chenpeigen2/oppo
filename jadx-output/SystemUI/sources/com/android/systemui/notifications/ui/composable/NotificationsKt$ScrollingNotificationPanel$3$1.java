package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationsKt$ScrollingNotificationPanel$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollState $contentScrollState;
    final /* synthetic */ NotificationsPlaceholderViewModel $viewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.notifications.ui.composable.NotificationsKt$ScrollingNotificationPanel$3$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ NotificationsPlaceholderViewModel $viewModel;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$viewModel.setScrollState((ShadeScrollState) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsKt$ScrollingNotificationPanel$3$1(ScrollState scrollState, NotificationsPlaceholderViewModel notificationsPlaceholderViewModel, Continuation continuation) {
        super(2, continuation);
        this.$contentScrollState = scrollState;
        this.$viewModel = notificationsPlaceholderViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationsKt$ScrollingNotificationPanel$3$1(this.$contentScrollState, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationsKt$ScrollingNotificationPanel$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScrollState scrollState = this.$contentScrollState;
            NotificationsKt$$ExternalSyntheticLambda10 notificationsKt$$ExternalSyntheticLambda10 = new NotificationsKt$$ExternalSyntheticLambda10(2);
            notificationsKt$$ExternalSyntheticLambda10.f$0 = scrollState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(notificationsKt$$ExternalSyntheticLambda10);
            NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.$viewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$viewModel = notificationsPlaceholderViewModel;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowSnapshotFlow.collect(anonymousClass2, this) == coroutine_suspended) {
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
