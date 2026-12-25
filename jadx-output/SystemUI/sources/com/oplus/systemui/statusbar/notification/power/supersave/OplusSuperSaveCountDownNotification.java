package com.oplus.systemui.statusbar.notification.power.supersave;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.os.UserHandle;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSuperSaveCountDownNotification {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_SUPER_SAVE_ENTERED_COUNT_DOWN_INTENT = "com.oplus.supersave.entered.countdown.dialog";
    public static final String OPLUS_SUPER_SAVE_ENTER_COUNT_DOWN_INTENT_DELETE = "com.oplus.supersave.enter.countdown.dialog.delete";
    private static final String PACKAGE_NAME = "com.android.systemui";
    private final OplusSuperSaveNoticeCallback callback;
    private final Context context;
    private final NotificationManager notificationManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSuperSaveCountDownNotification(Context context, NotificationManager notificationManager, OplusSuperSaveNoticeCallback oplusSuperSaveNoticeCallback) {
        this.context = context;
        this.notificationManager = notificationManager;
        this.callback = oplusSuperSaveNoticeCallback;
    }

    public final void hide() {
        this.notificationManager.cancel(10016);
        this.callback.onDismiss();
    }

    public final void show(int i) throws Resources.NotFoundException {
        String string = this.context.getString(R.string.oplus_super_save_enter_notify_title);
        String quantityString = this.context.getResources().getQuantityString(R.plurals.oplus_super_save_enter_notify_des, i, Integer.valueOf(i));
        this.notificationManager.notifyAsUser(null, 10016, new Notification.Builder(this.context, "ALR").setSmallIcon(R.drawable.battery_full_notification).setContentTitle(string).setContentText(quantityString).setStyle(new Notification.BigTextStyle().bigText(quantityString)).setVisibility(1).setCategory("sys").setPriority(0).setContentIntent(PendingIntent.getBroadcast(this.context, 0, UtilsKt$$ExternalSyntheticOutline0.m(OPLUS_SUPER_SAVE_ENTERED_COUNT_DOWN_INTENT, "com.android.systemui"), 33554432)).setDeleteIntent(PendingIntent.getBroadcast(this.context, 0, UtilsKt$$ExternalSyntheticOutline0.m(OPLUS_SUPER_SAVE_ENTER_COUNT_DOWN_INTENT_DELETE, "com.android.systemui"), 33554432)).setOnlyAlertOnce(true).build(), UserHandle.ALL);
    }
}
