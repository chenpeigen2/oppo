package com.android.systemui.statusbar.notification.row;

import android.app.NotificationManager;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationMenuRow$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ NotificationMenuRow f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List<ExpandableNotificationRow> attachedChildren;
        NotificationMenuRow notificationMenuRow = this.f$0;
        Boolean bool = (Boolean) obj2;
        try {
            ((NotificationManager) notificationMenuRow.mContext.getSystemService(NotificationManager.class)).setAssistantClassificationTypeState(((Integer) obj).intValue(), bool.booleanValue());
            if (!bool.booleanValue() && (attachedChildren = notificationMenuRow.mParent.getAttachedChildren()) != null) {
                Iterator<ExpandableNotificationRow> it = attachedChildren.iterator();
                while (it.hasNext()) {
                    it.next().getEntryAdapter().onBundleDisabledForEntry();
                }
            }
        } catch (Exception e) {
            Log.e("NotificationMenuRow", "Couldn't set bundle state", e);
        }
        return Unit.INSTANCE;
    }
}
