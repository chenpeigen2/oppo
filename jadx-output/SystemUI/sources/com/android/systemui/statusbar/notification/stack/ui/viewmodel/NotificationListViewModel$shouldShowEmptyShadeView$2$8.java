package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import com.android.systemui.util.ui.AnimatableEvent;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class NotificationListViewModel$shouldShowEmptyShadeView$2$8 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationListViewModel$shouldShowEmptyShadeView$2$8 notificationListViewModel$shouldShowEmptyShadeView$2$8 = new NotificationListViewModel$shouldShowEmptyShadeView$2$8(3, (Continuation) obj3);
        notificationListViewModel$shouldShowEmptyShadeView$2$8.L$0 = (NotificationListViewModel.VisibilityChange) obj;
        notificationListViewModel$shouldShowEmptyShadeView$2$8.L$1 = (Pair) obj2;
        return notificationListViewModel$shouldShowEmptyShadeView$2$8.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotificationListViewModel.VisibilityChange visibilityChange = (NotificationListViewModel.VisibilityChange) this.L$0;
        Pair pair = (Pair) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new AnimatableEvent(Boxing.boxBoolean(visibilityChange.getVisible()), ((Boolean) pair.component1()).booleanValue() && ((Boolean) pair.component2()).booleanValue() && visibilityChange.getCanAnimate());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
