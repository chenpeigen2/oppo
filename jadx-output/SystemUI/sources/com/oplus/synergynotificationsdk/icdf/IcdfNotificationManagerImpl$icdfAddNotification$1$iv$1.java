package com.oplus.synergynotificationsdk.icdf;

import com.oplus.synergynotificationsdk.SynergyNotificationManager;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfNotification;
import io.grpc.stub.ServerCalls;
import io.grpc.stub.StreamObserver;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IcdfNotificationManagerImpl$icdfAddNotification$1$iv$1 implements IcdfNotificationManagerImpl.Invoker {
    public /* synthetic */ StreamObserver $responseObserver;

    @Override // com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl.Invoker
    public final boolean addNotification(IcdfNotificationManagerOuterClass$IcdfNotification icdfNotificationManagerOuterClass$IcdfNotification) {
        IcdfNotificationController.INSTANCE.getClass();
        int appSettingsState = IcdfNotificationController.getAppSettingsState(SynergyNotificationManager.Companion.getInstance().getMAppContext(), "smart_connection_notification_sync_pad");
        if (appSettingsState != -1 && (appSettingsState == 0 || appSettingsState != 1)) {
            return true;
        }
        try {
            ((ServerCalls.ServerCallStreamObserverImpl) this.$responseObserver).onNext(icdfNotificationManagerOuterClass$IcdfNotification);
            return true;
        } catch (Exception unused) {
            return false;
        }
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
