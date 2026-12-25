package com.oplus.systemui.notification.extbutton;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ExtButtonControllerKt {
    public static final ExtButtonTrackFields extButtonTrackFields(ExpandableNotificationRow expandableNotificationRow) {
        StatusBarNotification sbn;
        String id;
        NotificationEntry entry = expandableNotificationRow.getEntry();
        if (entry == null || (sbn = entry.getSbn()) == null) {
            return null;
        }
        NotificationChannel channel = entry.getChannel();
        if (channel == null || (id = channel.getId()) == null) {
            Notification notification = sbn.getNotification();
            String channelId = notification != null ? notification.getChannelId() : null;
            id = channelId == null ? "" : channelId;
        }
        String packageName = sbn.getPackageName();
        if (packageName == null) {
            packageName = "";
        }
        String groupKey = sbn.getGroupKey();
        return new ExtButtonTrackFields(packageName, groupKey != null ? groupKey : "", id);
    }

    public static final void reportGroupPushExpose(ExpandableNotificationRow expandableNotificationRow) {
        ExtButtonTrackFields extButtonTrackFields = extButtonTrackFields(expandableNotificationRow);
        if (extButtonTrackFields == null) {
            return;
        }
        Context context = expandableNotificationRow.getContext();
        String packageName = extButtonTrackFields.getPackageName();
        String groupKey = extButtonTrackFields.getGroupKey();
        String channelId = extButtonTrackFields.getChannelId();
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        if (context == null) {
            return;
        }
        HashMap map = new HashMap();
        if (groupKey == null) {
            groupKey = "";
        }
        map.put("group_key", groupKey);
        if (packageName == null) {
            packageName = "";
        }
        map.put(HangViewsConstants.REPORT_APP_PACKAGE_NAME, packageName);
        if (channelId == null) {
            channelId = "";
        }
        map.put("channel_id", channelId);
        OplusTrackProxyUtil.onCommon(context, "20082", "group_push_expose", map);
    }

    public static final void reportSilentPopupWindowAction(ExpandableNotificationRow expandableNotificationRow, String str, String str2) {
        ExtButtonTrackFields extButtonTrackFields = extButtonTrackFields(expandableNotificationRow);
        if (extButtonTrackFields == null) {
            return;
        }
        Context context = expandableNotificationRow.getContext();
        String packageName = extButtonTrackFields.getPackageName();
        String groupKey = extButtonTrackFields.getGroupKey();
        String channelId = extButtonTrackFields.getChannelId();
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        if (context == null) {
            return;
        }
        HashMap map = new HashMap();
        if (packageName == null) {
            packageName = "";
        }
        map.put(HangViewsConstants.REPORT_APP_PACKAGE_NAME, packageName);
        if (str == null) {
            str = "";
        }
        map.put("click_button_type", str);
        if (groupKey == null) {
            groupKey = "";
        }
        map.put("group_key", groupKey);
        if (channelId == null) {
            channelId = "";
        }
        map.put("channel_id", channelId);
        if (str2 == null) {
            str2 = "";
        }
        map.put("result", str2);
        OplusTrackProxyUtil.onCommon(context, "20082", "silent_popup_window_action", map);
    }
}
