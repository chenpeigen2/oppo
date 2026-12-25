package com.oplus.synergynotificationsdk;

import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationController;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfNotification;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SynergyNotificationManager$mPcAddNotificationInvoker$1 implements IcdfNotificationManagerImpl.Invoker {
    public /* synthetic */ SynergyNotificationManager this$0;

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean addNotification(IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotification) {
        IcdfNotificationController.INSTANCE.getClass();
        int appSettingsState = IcdfNotificationController.getAppSettingsState(SynergyNotificationManager.Companion.getInstance().getMAppContext(), "smart_connection_notification_sync");
        if (appSettingsState != -1 && (appSettingsState == 0 || appSettingsState != 1)) {
            return true;
        }
        SynergyNotificationManager.access$onAddNotification(this.this$0, Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC, icdfNotificationManagerOuterClass$IcdfNotification);
        return true;
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean deleteNotification(String str) {
        return IcdfNotificationManagerImpl.Invoker.DefaultImpls.deleteNotification(this, str);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean error(int i) {
        return IcdfNotificationManagerImpl.Invoker.DefaultImpls.error(this, i);
    }

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean updateRanking(Map map) {
        return IcdfNotificationManagerImpl.Invoker.DefaultImpls.updateRanking(this, map);
    }
}
