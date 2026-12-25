package com.oplus.keyguard.utils;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AODNotificationDebugUtil {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.utils.AODNotificationDebugUtil$1, reason: invalid class name */
    public final class AnonymousClass1 extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            NotificationChannel notificationChannel = new NotificationChannel("AODDebugNotification", "AODDebugNotification", 4);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(notificationChannel);
            notificationManager.notify(0, new Notification.Builder(context, "AODDebugNotification").setSmallIcon(R.drawable.app_icon).setContentTitle("AODDebugNotification").setContentText("AODDebugNotification").setPriority(1).build());
            context.unregisterReceiver(this);
        }
    }

    public static void sendNotificationDelay(long j) {
        NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
        if (notificationShadeWindowView == null) {
            return;
        }
        Log.d("AODNotificationDebugUtil", "sendNotificationDelay " + j);
        Context context = notificationShadeWindowView.getContext();
        Intent intent = new Intent("com.android.systemui.aod.WAKEUP_TIME");
        intent.setPackage(context.getPackageName());
        ((AlarmManager) context.getSystemService("alarm")).setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + j, PendingIntent.getBroadcast(context, 0, intent, 335544320));
        context.registerReceiver(new AnonymousClass1(), new IntentFilter("com.android.systemui.aod.WAKEUP_TIME"), null, null, 2);
    }
}
