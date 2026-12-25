package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3 notificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3 = new NotificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3(3, (Continuation) obj3);
        notificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        notificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return notificationListViewModel$shouldShowEmptyShadeView_delegate$lambda$5$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            Object obj6 = objArr[4];
            boolean zBooleanValue = ((Boolean) objArr[5]).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
            ShadeMode shadeMode = (ShadeMode) obj5;
            NotificationListViewModel.VisibilityChange visibilityChange = ((Boolean) obj2).booleanValue() ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITH_ANIMATION : (((Boolean) obj3).booleanValue() && (shadeMode instanceof ShadeMode.Dual)) ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITH_ANIMATION : ((((Boolean) obj4).booleanValue() && (shadeMode instanceof ShadeMode.Single)) || zBooleanValue2) ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITHOUT_ANIMATION : zBooleanValue ? NotificationListViewModel.VisibilityChange.DISAPPEAR_WITH_ANIMATION : NotificationListViewModel.VisibilityChange.APPEAR_WITH_ANIMATION;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
            this.label = 1;
            if (flowCollector.emit(visibilityChange, this) == coroutine_suspended) {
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
