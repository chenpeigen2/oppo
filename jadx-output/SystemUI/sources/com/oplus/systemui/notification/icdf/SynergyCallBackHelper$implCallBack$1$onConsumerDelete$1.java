package com.oplus.systemui.notification.icdf;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1 implements Runnable {
    public /* synthetic */ String $key;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SynergyCallBackHelper this$0;

    public /* synthetic */ SynergyCallBackHelper$implCallBack$1$onConsumerDelete$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationEntry notificationEntryAccess$findNotificationEntryWithKey = SynergyCallBackHelper.access$findNotificationEntryWithKey(this.this$0, this.$key);
                SynergyCallBackHelper synergyCallBackHelper = this.this$0;
                if (notificationEntryAccess$findNotificationEntryWithKey == null) {
                    SynergyCallBackHelper.access$alert(synergyCallBackHelper, 2);
                    break;
                } else {
                    synergyCallBackHelper.getIcdfNotificationHelper().onConsumerDelete(notificationEntryAccess$findNotificationEntryWithKey);
                    break;
                }
            case 1:
                this.this$0.getIcdfNotificationHelper().onHeadsUpUnpinned(this.$key);
                break;
            default:
                NotificationEntry notificationEntryAccess$findNotificationEntryWithKey2 = SynergyCallBackHelper.access$findNotificationEntryWithKey(this.this$0, this.$key);
                SynergyCallBackHelper synergyCallBackHelper2 = this.this$0;
                if (notificationEntryAccess$findNotificationEntryWithKey2 == null) {
                    SynergyCallBackHelper.access$alert(synergyCallBackHelper2, 2);
                    break;
                } else {
                    synergyCallBackHelper2.getIcdfNotificationHelper().onNotificationClicked(notificationEntryAccess$findNotificationEntryWithKey2);
                    break;
                }
        }
    }
}
