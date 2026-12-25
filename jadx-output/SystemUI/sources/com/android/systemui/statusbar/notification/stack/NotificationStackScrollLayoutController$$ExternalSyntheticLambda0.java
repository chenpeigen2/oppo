package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.NotificationLockscreenUserManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda0 implements NotificationLockscreenUserManager.NotificationStateChangedListener {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.NotificationStateChangedListener
    public final void onNotificationStateChanged() {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.f$0;
        boolean z = NotificationStackScrollLayoutController.DEBUG;
        notificationStackScrollLayoutController.updateSensitivenessWithAnimation(false);
    }
}
