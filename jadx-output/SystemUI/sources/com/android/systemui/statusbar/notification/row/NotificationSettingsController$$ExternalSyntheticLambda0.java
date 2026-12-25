package com.android.systemui.statusbar.notification.row;

import android.database.ContentObserver;
import android.net.Uri;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationSettingsController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationSettingsController f$0;
    public /* synthetic */ Uri f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationSettingsController notificationSettingsController = this.f$0;
        notificationSettingsController.mSecureSettings.registerContentObserverForUserSync(this.f$1, false, (ContentObserver) notificationSettingsController.mContentObserver, notificationSettingsController.mUserTracker.getUserId());
    }
}
