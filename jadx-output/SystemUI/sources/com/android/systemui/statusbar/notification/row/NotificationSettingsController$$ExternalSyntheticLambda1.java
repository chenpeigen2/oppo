package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import android.os.Handler;
import com.android.systemui.statusbar.notification.row.NotificationSettingsController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationSettingsController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotificationSettingsController f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ NotificationSettingsController.Listener f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationSettingsController notificationSettingsController = this.f$0;
        Uri uri = this.f$1;
        NotificationSettingsController.Listener listener = this.f$2;
        int userId = notificationSettingsController.mUserTracker.getUserId();
        String stringForUser = notificationSettingsController.mSecureSettings.getStringForUser(uri == null ? null : uri.getLastPathSegment(), userId);
        Handler handler = notificationSettingsController.mMainHandler;
        NotificationSettingsController$$ExternalSyntheticLambda3 notificationSettingsController$$ExternalSyntheticLambda3 = new NotificationSettingsController$$ExternalSyntheticLambda3(0);
        notificationSettingsController$$ExternalSyntheticLambda3.f$0 = listener;
        notificationSettingsController$$ExternalSyntheticLambda3.f$1 = uri;
        notificationSettingsController$$ExternalSyntheticLambda3.f$2 = userId;
        notificationSettingsController$$ExternalSyntheticLambda3.f$3 = stringForUser;
        VarHandle.storeStoreFence();
        handler.post(notificationSettingsController$$ExternalSyntheticLambda3);
    }
}
