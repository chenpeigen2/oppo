package com.android.systemui.statusbar;

import android.os.RemoteException;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationRemoteInputManager$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ NotificationRemoteInputManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationRemoteInputManager.RemoteInputListener remoteInputListener;
        NotificationRemoteInputManager notificationRemoteInputManager = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            boolean z = NotificationRemoteInputManager.ENABLE_REMOTE_INPUT;
        } else if (notificationRemoteInputManager.mStatusBarStateController.getState() != 1) {
            try {
                notificationRemoteInputManager.mBarService.clearNotificationEffects();
            } catch (RemoteException unused) {
            }
        }
        if (zBooleanValue || (remoteInputListener = notificationRemoteInputManager.mRemoteInputListener) == null) {
            return;
        }
        ((RemoteInputCoordinator) remoteInputListener).onPanelCollapsed();
    }
}
