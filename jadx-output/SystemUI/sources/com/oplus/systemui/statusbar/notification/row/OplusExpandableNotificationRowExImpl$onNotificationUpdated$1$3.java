package com.oplus.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundViewExt;
import com.android.systemui.util.HeadsUpToZoomUtils;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplus.systemui.statusbar.util.MCSUtil;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow $it;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OplusExpandableNotificationRowExImpl$onNotificationUpdated$1$3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotificationBackgroundViewExt ext;
        switch (this.$r8$classId) {
            case 0:
                if (this.$it.isAttachedToWindow() && this.$it.getEntry() != null) {
                    ((OplusExpandableNotificationRowExImpl) this.this$0).updateExtButton(this.$it);
                    break;
                }
                break;
            default:
                Context context = this.$it.getContext();
                String str = (String) this.this$0;
                str.getClass();
                Drawable applicationIcon = HeadsUpToZoomUtils.getApplicationIcon(context, str);
                if (applicationIcon != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(this.$it.getContext().getResources(), HeadsUpToZoomUtils.drawableToBitmap(applicationIcon));
                    NotificationBackgroundView notificationBackgroundView = this.$it.mBackgroundNormal;
                    if (notificationBackgroundView != null && (ext = notificationBackgroundView.getExt()) != null) {
                        ext.setIcon(bitmapDrawable);
                    }
                }
                OplusNotificationLogger.logNotificationZOOM("OplusExpandableNotificationRowExImpl", "onZoomTransitionAnimationStart row pkg=" + ((String) this.this$0) + " drawable=" + applicationIcon);
                Context context2 = this.$it.getContext();
                StatusBarNotification sbn = this.$it.getEntry().getSbn();
                String str2 = (String) this.this$0;
                Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
                if (!TextUtils.isEmpty(str2)) {
                    HashMap map = new HashMap();
                    map.put("channel_id", sbn.getNotification().getChannelId());
                    map.put("channel_name", "");
                    map.put("notification_source", MCSUtil.isMCSPkg(sbn.getPackageName(), sbn.getOpPkg()) ? "opush" : "local");
                    map.put(IssueRecordingService.EXTRA_NOTIFICATION_ID, String.valueOf(sbn.getId()));
                    map.put("pkg", sbn.getPackageName());
                    map.put(KeyBaseController.MAGIC_KEY_APP_NAME, AppInfoUtil.getAppNameByPkgName(context2, sbn.getPackageName()));
                    map.put("event_screen_orientation", NotificationStatisticUtil.getScreenOrientation(context2));
                    map.put("oplus_notification_zoom_pkg", str2);
                    OplusTrackProxyUtil.onCommon(context2, "20082", "oplus_notification_fling_zoom", map);
                    break;
                }
                break;
        }
    }
}
