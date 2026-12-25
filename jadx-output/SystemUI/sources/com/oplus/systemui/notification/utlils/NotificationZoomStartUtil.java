package com.oplus.systemui.notification.utlils;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.fullscreen.FullscreenTaskOperations;
import com.oplus.content.OplusIntent;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationZoomStartUtil {
    public static final NotificationZoomStartUtil INSTANCE = new NotificationZoomStartUtil();
    private static final String TAG = "NotificationZoomStartUtil";

    public static final void startZoomFromNotification(Intent intent, String str, Integer num, String str2, int i, String str3, boolean z) {
        if (num == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationZoomStartUtil-->startZoomFromNotification fail, userId is null");
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(FullscreenTaskOperations.KEY_ZOOM_LAUNCH_FLAGS, i);
        bundle.putInt("extra_window_mode", 100);
        bundle.putString("launch_source_type", "android".equals(str3) ? "opushnotification" : "localnotification");
        bundle.putString("notificationStartFrom", "startWithoutAnim");
        OplusIntent.setOplusFlags(intent, 2048);
        OplusZoomWindowManager.getInstance().startZoomWindow(intent, bundle, num.intValue(), str2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("NotificationZoomStartUtil-->", "SystemUi--Notification", ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "startZoomFromNotification success, callPkg: ", str2, ", scene: ", ", notifyClickToNms: "), z);
        }
        if (z) {
            OplusNotificationUtil.notifyClickToNms(str);
        }
    }

    public static final void startZoomFromNotification(Intent intent, String str, Integer num, String str2, int i, String str3) {
        startZoomFromNotification(intent, str, num, str2, i, str3, true);
    }
}
