package com.oplus.systemui.statusbar.notification.util;

import android.app.Notification;
import android.app.PendingIntent;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OpNotificationUtils {
    public static PendingIntent getDefaultIntent(Notification notification) {
        if (notification == null) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "OpNotificationUtils", "getPIntentByNotification entry is null");
            return null;
        }
        PendingIntent pendingIntent = notification.contentIntent;
        return pendingIntent != null ? pendingIntent : notification.fullScreenIntent;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle getSupportZoomBundle(android.content.Context r6, com.android.systemui.statusbar.notification.collection.NotificationEntry r7, android.app.PendingIntent r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.util.OpNotificationUtils.getSupportZoomBundle(android.content.Context, com.android.systemui.statusbar.notification.collection.NotificationEntry, android.app.PendingIntent, boolean, boolean):android.os.Bundle");
    }

    public static boolean isGrayscaleOplus(ImageView imageView, OplusContrastColorUtil oplusContrastColorUtil, Notification notification, Boolean bool) {
        if (bool.booleanValue() || OplusNotificationSmallIconUtil.useAppIconForSmallIcon(notification)) {
            return false;
        }
        Object tag = imageView.getTag(R.id.icon_is_grayscale);
        if (tag != null) {
            return Boolean.TRUE.equals(tag);
        }
        boolean zIsGrayscaleIcon = oplusContrastColorUtil.isGrayscaleIcon(imageView.getDrawable());
        imageView.setTag(R.id.icon_is_grayscale, Boolean.valueOf(zIsGrayscaleIcon));
        return zIsGrayscaleIcon;
    }

    public static boolean isNormalScreen() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isTablet()) {
            return false;
        }
        return !FeatureOption.isLargeScreenFolding() || DeviceStateController.getInstance().isFolding();
    }
}
