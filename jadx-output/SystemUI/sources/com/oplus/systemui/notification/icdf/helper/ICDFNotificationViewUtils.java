package com.oplus.systemui.notification.icdf.helper;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.observer.GlobalBannerSwitchObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ICDFNotificationViewUtils {
    public static final ICDFNotificationViewUtils INSTANCE = new ICDFNotificationViewUtils();

    public static final boolean canShowBanner(NotificationEntry notificationEntry) {
        boolean z = false;
        if (!GlobalBannerSwitchObserver.INSTANCE.getGlobalBannerSwitchEnabled()) {
            return false;
        }
        NotificationChannel channel = notificationEntry.getChannel();
        int importance = channel != null ? channel.getImportance() : 3;
        if (notificationEntry.getImportance() > 3 && importance > 3) {
            z = true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            String key = notificationEntry.getKey();
            int importance2 = notificationEntry.getImportance();
            NotificationChannel channel2 = notificationEntry.getChannel();
            String strValueOf = channel2 != null ? Integer.valueOf(channel2.getImportance()) : "";
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(importance2, "row key: ", key, ", entry.importance: ", ", entry.channel.importance: ");
            sbM4621m.append(strValueOf);
            Log.d("SystemUi--Notification", "ICDF Builder-->".concat(sbM4621m.toString()));
        }
        return z;
    }

    public static final Drawable getAppIconByPkgName(NotificationEntry notificationEntry) {
        Context context;
        PackageManager packageManager;
        try {
            ExpandableNotificationRow row = notificationEntry.getRow();
            if (row != null && (context = row.getContext()) != null && (packageManager = context.getPackageManager()) != null) {
                return packageManager.getApplicationIcon(notificationEntry.getSbn().getPackageName());
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static final String getAppNameByPkgName(NotificationEntry notificationEntry) {
        Context context;
        PackageManager packageManager;
        try {
            ExpandableNotificationRow row = notificationEntry.getRow();
            if (row != null && (context = row.getContext()) != null && (packageManager = context.getPackageManager()) != null) {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(notificationEntry.getSbn().getPackageName(), 0)).toString();
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static final CharSequence getHeaderText(NotificationEntry notificationEntry) {
        Bundle bundle = notificationEntry.getSbn().getNotification().extras;
        CharSequence charSequence = bundle.getCharSequence("android.text");
        return charSequence == null ? bundle.getCharSequence("android.title") : charSequence;
    }
}
