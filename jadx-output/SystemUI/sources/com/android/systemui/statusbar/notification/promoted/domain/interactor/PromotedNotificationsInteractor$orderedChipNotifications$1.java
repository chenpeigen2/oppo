package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.statusbar.notification.promoted.domain.interactor.PromotedNotificationsInteractor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class PromotedNotificationsInteractor$orderedChipNotifications$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ Object L$3;
    int label;

    public static final void invokeSuspend$addToList(List list, List list2, PromotedNotificationsInteractor.NotifAndPromotedContent notifAndPromotedContent) {
        if (notifAndPromotedContent == null || list.contains(notifAndPromotedContent.getKey())) {
            return;
        }
        list2.add(notifAndPromotedContent);
        list.add(notifAndPromotedContent.getKey());
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        PromotedNotificationsInteractor$orderedChipNotifications$1 promotedNotificationsInteractor$orderedChipNotifications$1 = new PromotedNotificationsInteractor$orderedChipNotifications$1(5, (Continuation) obj5);
        promotedNotificationsInteractor$orderedChipNotifications$1.L$0 = (PromotedNotificationsInteractor.NotifAndPromotedContent) obj;
        promotedNotificationsInteractor$orderedChipNotifications$1.L$1 = (PromotedNotificationsInteractor.NotifAndPromotedContent) obj2;
        promotedNotificationsInteractor$orderedChipNotifications$1.L$2 = (PromotedNotificationsInteractor.NotifAndPromotedContent) obj3;
        promotedNotificationsInteractor$orderedChipNotifications$1.L$3 = (List) obj4;
        return promotedNotificationsInteractor$orderedChipNotifications$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromotedNotificationsInteractor.NotifAndPromotedContent notifAndPromotedContent = (PromotedNotificationsInteractor.NotifAndPromotedContent) this.L$0;
        PromotedNotificationsInteractor.NotifAndPromotedContent notifAndPromotedContent2 = (PromotedNotificationsInteractor.NotifAndPromotedContent) this.L$1;
        PromotedNotificationsInteractor.NotifAndPromotedContent notifAndPromotedContent3 = (PromotedNotificationsInteractor.NotifAndPromotedContent) this.L$2;
        List list = (List) this.L$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        invokeSuspend$addToList(arrayList2, arrayList, notifAndPromotedContent);
        invokeSuspend$addToList(arrayList2, arrayList, notifAndPromotedContent2);
        invokeSuspend$addToList(arrayList2, arrayList, notifAndPromotedContent3);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            invokeSuspend$addToList(arrayList2, arrayList, (PromotedNotificationsInteractor.NotifAndPromotedContent) it.next());
        }
        return arrayList;
    }
}
