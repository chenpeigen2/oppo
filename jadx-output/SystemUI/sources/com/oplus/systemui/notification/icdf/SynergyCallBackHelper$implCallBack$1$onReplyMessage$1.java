package com.oplus.systemui.notification.icdf;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyCallBackHelper$implCallBack$1$onReplyMessage$1 implements Runnable {
    public /* synthetic */ int $actionId;
    public /* synthetic */ String $key;
    public /* synthetic */ String $replyMsg;
    public /* synthetic */ SynergyCallBackHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationEntry notificationEntryAccess$findNotificationEntryWithKey = SynergyCallBackHelper.access$findNotificationEntryWithKey(this.this$0, this.$key);
        SynergyCallBackHelper synergyCallBackHelper = this.this$0;
        if (notificationEntryAccess$findNotificationEntryWithKey == null) {
            SynergyCallBackHelper.access$alert(synergyCallBackHelper, 2);
            return;
        }
        if (synergyCallBackHelper.getIcdfNotificationHelper().onReplyMessage(notificationEntryAccess$findNotificationEntryWithKey, this.$replyMsg, this.$actionId)) {
            return;
        }
        SynergyCallBackHelper.access$alert(synergyCallBackHelper, 1);
    }
}
