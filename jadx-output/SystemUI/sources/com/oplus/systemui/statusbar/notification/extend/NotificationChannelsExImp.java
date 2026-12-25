package com.oplus.systemui.statusbar.notification.extend;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.collection.NotificationChannelsEx;
import com.android.systemui.util.NotificationChannels;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationChannelsExImp implements NotificationChannelsEx {
    public static final long[] SYSTEM_AVERTOR_NOTICE_VIBRATION = {100, 200, 300};

    @Override // com.android.systemui.statusbar.notification.collection.NotificationChannelsEx
    public final NotificationChannel buildNewBatteryChannel(Context context, NotificationManager notificationManager) {
        notificationManager.deleteNotificationChannel(NotificationChannels.BATTERY);
        NotificationChannels.BATTERY = "BAT_NEW";
        NotificationChannel notificationChannel = new NotificationChannel("BAT_NEW", context.getString(R.string.notification_channel_battery), 5);
        notificationChannel.setSound(null, null);
        notificationChannel.setBlockable(true);
        return notificationChannel;
    }

    @Override // com.android.systemui.statusbar.notification.collection.NotificationChannelsEx
    public final void createAll(Context context, NotificationManager notificationManager) {
        OplusUiOffloadThread oplusUiOffloadThread = OplusUiOffloadThread.getInstance();
        NotificationChannelsExImp$$ExternalSyntheticLambda0 notificationChannelsExImp$$ExternalSyntheticLambda0 = new NotificationChannelsExImp$$ExternalSyntheticLambda0();
        notificationChannelsExImp$$ExternalSyntheticLambda0.f$0 = this;
        notificationChannelsExImp$$ExternalSyntheticLambda0.f$1 = context;
        notificationChannelsExImp$$ExternalSyntheticLambda0.f$2 = notificationManager;
        VarHandle.storeStoreFence();
        oplusUiOffloadThread.runOnSubThread(notificationChannelsExImp$$ExternalSyntheticLambda0);
    }
}
