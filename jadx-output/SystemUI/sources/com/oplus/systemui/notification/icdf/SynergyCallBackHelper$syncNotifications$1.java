package com.oplus.systemui.notification.icdf;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyCallBackHelper$syncNotifications$1 implements Runnable {
    public /* synthetic */ ArrayList $entries;
    public /* synthetic */ IcdfNotificationManagerImpl.Invoker $iv;
    public /* synthetic */ List $onGoingList;
    public /* synthetic */ SynergyCallBackHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.$entries;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(arrayList.size(), "syncNotifications start add entries.size = ", "PC_Synergy-->", "SystemUi--Notification");
        }
        int i = 0;
        this.this$0.getIcdfNotificationHelper().setInvoker(0, this.$iv);
        Iterator it = this.$entries.iterator();
        while (it.hasNext()) {
            this.this$0.getIcdfNotificationHelper().onAddNotification((NotificationEntry) it.next(), 0, false, ((Boolean) ((ArrayList) this.$onGoingList).get(i)).booleanValue(), this.$iv);
            i++;
        }
        SynergyCallBackHelper.access$updateRanking(this.this$0);
    }
}
