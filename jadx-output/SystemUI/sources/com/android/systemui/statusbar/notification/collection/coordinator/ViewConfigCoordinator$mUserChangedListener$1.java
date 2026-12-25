package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewConfigCoordinator$mUserChangedListener$1 implements NotificationLockscreenUserManager.UserChangedListener {
    public /* synthetic */ ViewConfigCoordinator this$0;

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
    public final void onUserChanged(int i) {
        ViewConfigCoordinator viewConfigCoordinator = this.this$0;
        ColorUpdateLogger colorUpdateLogger = viewConfigCoordinator.colorUpdateLogger;
        int i2 = ColorUpdateLogger.$r8$clinit;
        colorUpdateLogger.logTriggerEvent("VCC.mUserChangedListener.onUserChanged()", null);
        ViewConfigCoordinator.access$applyChangesOnUserSwitched(viewConfigCoordinator);
    }
}
