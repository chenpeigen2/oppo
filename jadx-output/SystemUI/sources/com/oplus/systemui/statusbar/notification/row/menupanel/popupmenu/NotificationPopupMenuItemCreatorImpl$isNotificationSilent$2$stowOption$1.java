package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.service.notification.StatusBarNotification;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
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
/* loaded from: classes8.dex */
final class NotificationPopupMenuItemCreatorImpl$isNotificationSilent$2$stowOption$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationCenterHelper $helper;
    final /* synthetic */ StatusBarNotification $sbn;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPopupMenuItemCreatorImpl$isNotificationSilent$2$stowOption$1(NotificationCenterHelper notificationCenterHelper, StatusBarNotification statusBarNotification, Continuation continuation) {
        super(2, continuation);
        this.$helper = notificationCenterHelper;
        this.$sbn = statusBarNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationPopupMenuItemCreatorImpl$isNotificationSilent$2$stowOption$1(this.$helper, this.$sbn, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationPopupMenuItemCreatorImpl$isNotificationSilent$2$stowOption$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(this.$helper.getStowOption(this.$sbn.getPackageName(), this.$sbn.getUid(), -1));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
