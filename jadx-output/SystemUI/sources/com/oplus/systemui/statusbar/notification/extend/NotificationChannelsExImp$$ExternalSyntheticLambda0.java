package com.oplus.systemui.statusbar.notification.extend;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.provider.Settings;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.notification.power.supersave.OplusSuperSaveControllerImpl;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationChannelsExImp$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationChannelsExImp f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ NotificationManager f$2;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f$1;
        NotificationManager notificationManager = this.f$2;
        NotificationFeatureOption.INSTANCE.getClass();
        if (NotificationFeatureOption.isEnvelopSupport) {
            notificationManager.createNotificationChannel(new NotificationChannel("ENVELOPE", context.getString(R.string.envelope_settings_assit_name), 4));
        }
        notificationManager.createNotificationChannel(new NotificationChannel("BLOCK_BANNER", context.getString(R.string.state_button_no_disturb), 4));
        NotificationChannel notificationChannel = new NotificationChannel("channel_dnd_notice", context.getString(R.string.dnd_notice_channel_name), 4);
        notificationChannel.setVibrationPattern(null);
        notificationChannel.setSound(null, null);
        notificationManager.createNotificationChannel(notificationChannel);
        notificationManager.createNotificationChannel(new NotificationChannel("after_sale_mode_notice", context.getString(R.string.maintenance_space_status_notice), 4));
        NotificationChannel notificationChannel2 = new NotificationChannel("SYSTEM_AVERTOR_NOTICE_CHANNEL", context.getString(R.string.system_avatar_title), 4);
        notificationChannel2.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
        notificationChannel2.enableVibration(true);
        notificationChannel2.setVibrationPattern(NotificationChannelsExImp.SYSTEM_AVERTOR_NOTICE_VIBRATION);
        notificationManager.createNotificationChannel(notificationChannel2);
        notificationManager.createNotificationChannel(new NotificationChannel(OplusSuperSaveControllerImpl.UN_STANDARD_CHARGE, context.getString(R.string.non_standard_charging_notification_channel), 3));
    }
}
