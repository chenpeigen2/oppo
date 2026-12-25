package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.oplus.systemui.notification.container.OplusNotificationContainerEx;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class SharedNotificationContainerViewModel$bounds$2$2 extends SuspendLambda implements Function5 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SharedNotificationContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$bounds$2$2(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = sharedNotificationContainerViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        SharedNotificationContainerViewModel$bounds$2$2 sharedNotificationContainerViewModel$bounds$2$2 = new SharedNotificationContainerViewModel$bounds$2$2(this.this$0, (Continuation) obj5);
        sharedNotificationContainerViewModel$bounds$2$2.Z$0 = zBooleanValue;
        sharedNotificationContainerViewModel$bounds$2$2.L$0 = (NotificationContainerBounds) obj2;
        sharedNotificationContainerViewModel$bounds$2$2.I$0 = iIntValue;
        sharedNotificationContainerViewModel$bounds$2$2.L$1 = (Triple) obj4;
        return sharedNotificationContainerViewModel$bounds$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        NotificationContainerBounds notificationContainerBounds = (NotificationContainerBounds) this.L$0;
        int i = this.I$0;
        Triple triple = (Triple) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        float fFloatValue = ((Number) triple.component1()).floatValue();
        boolean zBooleanValue = ((Boolean) triple.component2()).booleanValue();
        float fFloatValue2 = ((Number) triple.component3()).floatValue();
        boolean z2 = false;
        if (z) {
            NotificationContainerBounds.copy$default(notificationContainerBounds, notificationContainerBounds.getTop() - i, 0.0f, false, 6);
        } else {
            if (fFloatValue2 == 0.0f && !zBooleanValue) {
                z2 = true;
            }
            NotificationContainerBounds.copy$default(notificationContainerBounds, fFloatValue, 0.0f, z2, 2);
        }
        return ((OplusNotificationContainerEx) this.this$0.oplusNotificationContainerEx.get()).onNotificationContainerBounds(z, notificationContainerBounds, i, fFloatValue, zBooleanValue, fFloatValue2);
    }
}
