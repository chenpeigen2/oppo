package com.android.systemui.statusbar;

import android.net.Uri;
import android.os.UserHandle;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationLockscreenUserManagerImpl.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationLockscreenUserManagerImpl.AnonymousClass1 anonymousClass1 = this.f$0;
        int i = this.f$1;
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = anonymousClass1.this$0;
        Uri uri = NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN;
        notificationLockscreenUserManagerImpl.mLockscreenSettingsObserver.onChange(false, notificationLockscreenUserManagerImpl.mLockScreenUris, 0, UserHandle.of(i));
        notificationLockscreenUserManagerImpl.updateDpcSettings(i);
        notificationLockscreenUserManagerImpl.mKeyguardAllowingNotifications = notificationLockscreenUserManagerImpl.mKeyguardManager.getPrivateNotificationsAllowed();
    }
}
