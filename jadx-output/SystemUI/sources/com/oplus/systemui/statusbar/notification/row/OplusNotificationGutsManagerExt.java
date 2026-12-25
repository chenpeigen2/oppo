package com.oplus.systemui.statusbar.notification.row;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.helper.SmallAppHelper;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationGutsManagerExt {
    private static final String EXTRA_FRAGMENT_ARG_KEY = ":settings:fragment_args_key";
    private static final String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":settings:show_fragment_args";
    public static final OplusNotificationGutsManagerExt INSTANCE = new OplusNotificationGutsManagerExt();
    private static final String TAG = "OplusNotificationGutsManagerExt";

    public final void startOplusAppNotificationSettingsActivity(Context context, NotificationActivityStarter notificationActivityStarter, int i, ExpandableNotificationRow expandableNotificationRow) {
        NotificationEntry entry = expandableNotificationRow != null ? expandableNotificationRow.getEntry() : null;
        if ((entry != null ? entry.getSbn() : null) == null || notificationActivityStarter == null) {
            return;
        }
        StatusBarNotification sbn = entry.getSbn();
        String packageName = sbn.getPackageName();
        Notification notification = sbn.getNotification();
        boolean zIsSmallApp = SmallAppHelper.Companion.isSmallApp(sbn);
        String string = notification.extras.getString("small_app_package", "");
        String string2 = notification.extras.getString("small_app_name", "");
        String id = entry.getChannel().getId();
        if (id == null) {
            id = "miscellaneous";
        }
        Intent intent = new Intent();
        try {
            Bundle bundle = new Bundle();
            intent.putExtra(":settings:fragment_args_key", id);
            bundle.putString(":settings:fragment_args_key", id);
            intent.putExtra(":settings:show_fragment_args", bundle);
            Set set = AppInfoUtil.BLACK_DND_PACKAGES;
            String multiAppName = OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(UserHandle.getUserId(i))) ? OplusMultiAppUtils.getMultiAppName(Integer.valueOf(UserHandle.getUserId(i)), packageName) : AppInfoUtil.getAppNameByPkgName(context, packageName);
            intent.setAction("com.oplus.notificationmanager.app.detail");
            intent.putExtra("small_app", zIsSmallApp);
            if (zIsSmallApp) {
                packageName = string;
            }
            intent.putExtra("pkg_name", packageName);
            if (!zIsSmallApp) {
                string2 = multiAppName;
            }
            intent.putExtra(KeyBaseController.MAGIC_KEY_APP_NAME, string2);
            intent.putExtra("uid", i);
            intent.putExtra("android.provider.extra.CHANNEL_ID", id);
            intent.putExtra("notificationStartFrom", "startWithoutAnim");
            intent.addFlags(268435456);
            if (intent.resolveActivity(context.getPackageManager()) == null) {
                LogUtil.e$default(LogUtil.TAG_NOTIFICATION, TAG, "no activity find for com.oplus.notificationmanager.app.detail", null, 8);
                return;
            }
        } catch (Exception e) {
            MotionLayout$$ExternalSyntheticOutline0.m("e", e.getLocalizedMessage(), TAG);
        }
        notificationActivityStarter.startNotificationGutsIntent(intent, i, expandableNotificationRow);
    }
}
