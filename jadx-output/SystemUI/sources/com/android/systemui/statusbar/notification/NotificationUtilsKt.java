package com.android.systemui.statusbar.notification;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class NotificationUtilsKt {
    private static final String TAG = "NotificationUtils";
    private static final String WECHAT_PACKAGE_NAME = "com.tencent.mm";
    private static final String WECHAT_SILENT_CHANNEL_ID = "reminder_channel_id";

    public static final String getLogKey(StatusBarNotification statusBarNotification) {
        String key;
        if (statusBarNotification == null || (key = statusBarNotification.getKey()) == null) {
            return null;
        }
        return key.replace(OplusKeyguardSimInputViewController.LINE_BREAKS, "");
    }

    public static final String getLogKeyNonNull(PipelineEntry pipelineEntry) {
        return NotificationUtils.logKey(pipelineEntry);
    }

    public static final boolean isWechatCallingNotification(PipelineEntry pipelineEntry) {
        ListEntry listEntryAsListEntry;
        NotificationEntry representativeEntry;
        StatusBarNotification sbn;
        ListEntry listEntryAsListEntry2;
        NotificationEntry representativeEntry2;
        StatusBarNotification sbn2;
        Notification notification;
        ListEntry listEntryAsListEntry3;
        NotificationEntry representativeEntry3;
        StatusBarNotification sbn3;
        String packageName = (pipelineEntry == null || (listEntryAsListEntry3 = pipelineEntry.asListEntry()) == null || (representativeEntry3 = listEntryAsListEntry3.getRepresentativeEntry()) == null || (sbn3 = representativeEntry3.getSbn()) == null) ? null : sbn3.getPackageName();
        String channelId = (pipelineEntry == null || (listEntryAsListEntry2 = pipelineEntry.asListEntry()) == null || (representativeEntry2 = listEntryAsListEntry2.getRepresentativeEntry()) == null || (sbn2 = representativeEntry2.getSbn()) == null || (notification = sbn2.getNotification()) == null) ? null : notification.getChannelId();
        Integer numValueOf = (pipelineEntry == null || (listEntryAsListEntry = pipelineEntry.asListEntry()) == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (sbn = representativeEntry.getSbn()) == null) ? null : Integer.valueOf(sbn.getId());
        boolean z = numValueOf != null && 40 == numValueOf.intValue() && WECHAT_PACKAGE_NAME.equals(packageName) && WECHAT_SILENT_CHANNEL_ID.equals(channelId);
        if (z) {
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("packageName: ", packageName, ", channelId: ", channelId, ", notificationId: ");
            sbM.append(numValueOf);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, sbM.toString(), null, 8);
        }
        return z;
    }

    public static final String logKey(String str) {
        return NotificationUtils.logKey(str);
    }

    public static final String getLogKey(PipelineEntry pipelineEntry) {
        if (pipelineEntry != null) {
            return NotificationUtils.logKey(pipelineEntry);
        }
        return null;
    }
}
