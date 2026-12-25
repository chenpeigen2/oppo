package com.android.systemui.screenshot;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Environment;
import android.os.UserHandle;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotNotificationsController {
    private final Context context;
    private final DevicePolicyManager devicePolicyManager;
    public final int displayId;
    private final NotificationManager notificationManager;
    public final Resources res;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ScreenshotNotificationsController create(int i);
    }

    public ScreenshotNotificationsController(int i, Context context, NotificationManager notificationManager, DevicePolicyManager devicePolicyManager) {
        this.displayId = i;
        this.context = context;
        this.notificationManager = notificationManager;
        this.devicePolicyManager = devicePolicyManager;
        this.res = context.getResources();
    }

    private final String getExternalDisplayString() {
        return this.res.getString(R.string.screenshot_failed_external_display_indication);
    }

    public final void notifyCustomUriSaveError(String str) {
        showErrorNotification(str, this.context.getString(R.string.screenshot_custom_uri_save_fail_title, Environment.DIRECTORY_SCREENSHOTS));
    }

    public final void notifyScreenshotError(int i) {
        showErrorNotification(this.res.getString(i), this.res.getString(R.string.screenshot_failed_title));
    }

    public final void showErrorNotification(String str, String str2) {
        int i = this.displayId;
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, i != 0 ? Bundler$$ExternalSyntheticOutline0.m(" (", getExternalDisplayString(), ")") : "");
        Notification.Builder color = new Notification.Builder(this.context, "ALR").setTicker(str2).setContentTitle(str2).setContentText(strM).setSmallIcon(R.drawable.stat_notify_image_error).setWhen(System.currentTimeMillis()).setVisibility(1).setCategory(KeyBaseController.VALUE_START_RESULT_ERROR).setAutoCancel(true).setColor(this.context.getColor(android.R.color.system_notification_accent_color));
        Intent intentCreateAdminSupportIntent = this.devicePolicyManager.createAdminSupportIntent("policy_disable_screen_capture");
        if (intentCreateAdminSupportIntent != null) {
            color.setContentIntent(PendingIntent.getActivityAsUser(this.context, 0, intentCreateAdminSupportIntent, 67108864, null, UserHandle.CURRENT));
        }
        Context context = this.context;
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", context.getString(android.R.string.permdesc_useBiometric));
        color.addExtras(bundle);
        this.notificationManager.notify(i != 0 ? 1008 : 1, new Notification.BigTextStyle(color).bigText(strM).build());
    }
}
