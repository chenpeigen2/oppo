package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ShadeListBuilder$$ExternalSyntheticLambda20 implements Predicate {
    public /* synthetic */ ShadeListBuilder f$0;
    public /* synthetic */ List f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        NotifPromoter notifPromoter;
        ShadeListBuilder shadeListBuilder = this.f$0;
        List list = this.f$1;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        int i = 0;
        while (true) {
            if (i >= ((ArrayList) shadeListBuilder.mNotifPromoters).size()) {
                notifPromoter = null;
                break;
            }
            notifPromoter = (NotifPromoter) ((ArrayList) shadeListBuilder.mNotifPromoters).get(i);
            if (notifPromoter.shouldPromoteToTopLevel(notificationEntry)) {
                break;
            }
            i++;
        }
        notificationEntry.getAttachState().setPromoter(notifPromoter);
        boolean z = notifPromoter != null;
        if (z) {
            notificationEntry.setParent(GroupEntry.ROOT_ENTRY);
            list.add(notificationEntry);
        }
        return z;
    }
}
