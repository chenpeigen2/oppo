package com.android.systemui.statusbar;

import android.net.Uri;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        Uri uri = NotificationLockscreenUserManagerImpl.SHOW_LOCKSCREEN;
        if (!bool.booleanValue()) {
            notificationLockscreenUserManagerImpl.mLastLockTime.set(System.currentTimeMillis());
        }
        notificationLockscreenUserManagerImpl.mLocked.set(!bool.booleanValue());
        notificationLockscreenUserManagerImpl.notifyNotificationStateChanged();
    }
}
