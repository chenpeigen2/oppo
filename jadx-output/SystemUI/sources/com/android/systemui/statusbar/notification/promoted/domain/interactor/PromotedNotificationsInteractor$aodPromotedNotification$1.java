package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModel;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class PromotedNotificationsInteractor$aodPromotedNotification$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PromotedNotificationsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotedNotificationsInteractor$aodPromotedNotification$1(PromotedNotificationsInteractor promotedNotificationsInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promotedNotificationsInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromotedNotificationsInteractor$aodPromotedNotification$1 promotedNotificationsInteractor$aodPromotedNotification$1 = new PromotedNotificationsInteractor$aodPromotedNotification$1(this.this$0, (Continuation) obj3);
        promotedNotificationsInteractor$aodPromotedNotification$1.L$0 = (PromotedNotificationContentModels) obj;
        promotedNotificationsInteractor$aodPromotedNotification$1.L$1 = (List) obj2;
        return promotedNotificationsInteractor$aodPromotedNotification$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromotedNotificationContentModels promotedNotificationContentModels = (PromotedNotificationContentModels) this.L$0;
        List list = (List) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (promotedNotificationContentModels != null) {
            this.this$0.getClass();
            if (promotedNotificationContentModels.getPrivateVersion().getStyle() == PromotedNotificationContentModel.Style.Ineligible) {
                promotedNotificationContentModels = null;
            }
            if (promotedNotificationContentModels != null) {
                return promotedNotificationContentModels;
            }
        }
        this.this$0.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PromotedNotificationContentModels promotedContent = ((ActiveNotificationModel) it.next()).getPromotedContent();
            if (promotedContent == null || promotedContent.getPrivateVersion().getStyle() == PromotedNotificationContentModel.Style.Ineligible) {
                promotedContent = null;
            }
            if (promotedContent != null) {
                return promotedContent;
            }
        }
        return null;
    }
}
