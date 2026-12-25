package com.oplus.systemui.notification.icdf;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyCallBackHelper$implCallBack$1$onActionClicked$1 implements Runnable {
    public /* synthetic */ int $actionId;
    public /* synthetic */ Object $key;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SynergyCallBackHelper this$0;

    public /* synthetic */ SynergyCallBackHelper$implCallBack$1$onActionClicked$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationEntry notificationEntryAccess$findNotificationEntryWithKey = SynergyCallBackHelper.access$findNotificationEntryWithKey(this.this$0, (String) this.$key);
                SynergyCallBackHelper synergyCallBackHelper = this.this$0;
                if (notificationEntryAccess$findNotificationEntryWithKey == null) {
                    SynergyCallBackHelper.access$alert(synergyCallBackHelper, 2);
                    break;
                } else {
                    if (!synergyCallBackHelper.getIcdfNotificationHelper().onActionClicked(notificationEntryAccess$findNotificationEntryWithKey, this.$actionId)) {
                        SynergyCallBackHelper.access$alert(synergyCallBackHelper, 0);
                        break;
                    }
                }
                break;
            default:
                this.this$0.getIcdfNotificationHelper().removeInvoker(this.$actionId, (IcdfNotificationManagerImpl.Invoker) this.$key);
                break;
        }
    }
}
