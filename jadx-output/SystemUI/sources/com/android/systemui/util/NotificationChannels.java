package com.android.systemui.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.collection.NotificationChannelsEx;
import com.android.wm.shell.pip.tv.TvPipNotificationController;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationChannels implements CoreStartable {
    public static String BATTERY = "BAT";
    public final Context mContext;

    public NotificationChannels(Context context) {
        this.mContext = context;
    }

    public static void createAll(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        NotificationChannel notificationChannelBuildNewBatteryChannel = ((NotificationChannelsEx) DependencyEx.sDependency.getDependency(NotificationChannelsEx.class)).buildNewBatteryChannel(context, notificationManager);
        NotificationChannel notificationChannel = new NotificationChannel("ALR", context.getString(R.string.notification_channel_alerts), 4);
        NotificationChannel notificationChannel2 = new NotificationChannel("INS", context.getString(R.string.notification_channel_instant), 1);
        NotificationChannel notificationChannel3 = new NotificationChannel("STP", context.getString(R.string.notification_channel_setup), 3);
        notificationChannel3.setSound(null, null);
        notificationManager.createNotificationChannels(Arrays.asList(notificationChannel, notificationChannel2, notificationChannel3, new NotificationChannel("DSK", context.getString(R.string.notification_channel_storage), context.getPackageManager().hasSystemFeature("android.software.leanback") ? 3 : 2), createScreenshotChannel(context.getString(R.string.notification_channel_screenshot)), notificationChannelBuildNewBatteryChannel, new NotificationChannel("HNT", context.getString(R.string.notification_channel_hints), 3)));
        if (context.getPackageManager().hasSystemFeature("android.software.leanback")) {
            notificationManager.createNotificationChannel(new NotificationChannel(TvPipNotificationController.NOTIFICATION_CHANNEL, context.getString(com.android.wm.shell.R.string.notification_channel_tv_pip), 5));
        }
        NotificationChannel notificationChannel4 = new NotificationChannel("screen_record", context.getString(R.string.screenrecord_title), 3);
        notificationChannel4.setDescription(context.getString(R.string.screenrecord_channel_description));
        notificationChannel4.enableVibration(true);
        notificationManager.createNotificationChannel(notificationChannel4);
        ((NotificationChannelsEx) DependencyEx.sDependency.getDependency(NotificationChannelsEx.class)).createAll(context, notificationManager);
    }

    @VisibleForTesting
    public static NotificationChannel createScreenshotChannel(String str) {
        NotificationChannel notificationChannel = new NotificationChannel("SCN_HEADSUP", str, 4);
        notificationChannel.setSound(null, new AudioAttributes.Builder().setUsage(5).build());
        notificationChannel.setBlockable(true);
        return notificationChannel;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        createAll(this.mContext);
        ((NotificationManager) this.mContext.getSystemService(NotificationManager.class)).deleteNotificationChannel("GEN");
    }
}
