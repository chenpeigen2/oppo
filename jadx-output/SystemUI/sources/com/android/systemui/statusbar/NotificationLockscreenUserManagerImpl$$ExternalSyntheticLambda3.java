package com.android.systemui.statusbar;

import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import dagger.Lazy;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationLockscreenUserManagerImpl$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ NotificationLockscreenUserManagerImpl f$0;
    public /* synthetic */ Lazy f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationLockscreenUserManagerImpl notificationLockscreenUserManagerImpl = this.f$0;
        Lazy lazy = this.f$1;
        boolean z = notificationLockscreenUserManagerImpl.mConnectedToWifi.get();
        boolean zIsWifiConnectedWithValidSsid = ((WifiRepository) lazy.get()).isWifiConnectedWithValidSsid();
        if (z != zIsWifiConnectedWithValidSsid) {
            notificationLockscreenUserManagerImpl.mLastWifiConnectionTime.set(System.currentTimeMillis());
            notificationLockscreenUserManagerImpl.mConnectedToWifi.set(zIsWifiConnectedWithValidSsid);
            notificationLockscreenUserManagerImpl.notifyNotificationStateChanged();
        }
    }
}
