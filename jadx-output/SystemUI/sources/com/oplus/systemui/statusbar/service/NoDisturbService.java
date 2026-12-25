package com.oplus.systemui.statusbar.service;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.provider.Settings;
import com.android.keyguard.KeyguardUpdateMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NoDisturbService extends Service {
    private NotificationManager notificationManager;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Object systemService = getSystemService("notification");
        this.notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        Settings.Secure.putIntForUser(getApplicationContext().getContentResolver(), "qs_no_disturb", 0, KeyguardUpdateMonitor.getCurrentUser());
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(10008);
        }
        stopSelf();
        return super.onStartCommand(intent, i, i2);
    }
}
