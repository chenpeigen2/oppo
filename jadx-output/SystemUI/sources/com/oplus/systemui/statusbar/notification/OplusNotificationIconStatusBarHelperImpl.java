package com.oplus.systemui.statusbar.notification;

import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.notification.OplusNotificationIconStatusBarHelper;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationIconStatusBarHelperImpl extends OplusNotificationIconStatusBarHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusNotificationIconStatusBarHelperImpl";
    private final Lazy notificationCenterHelper;
    private final NotificationMediaManager notificationMediaManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusNotificationIconStatusBarHelperImpl(Lazy lazy, NotificationMediaManager notificationMediaManager) {
        this.notificationCenterHelper = lazy;
        this.notificationMediaManager = notificationMediaManager;
    }

    @Override // com.android.systemui.notification.OplusNotificationIconStatusBarHelper
    public boolean isOplusNormalSilent(NotificationEntry notificationEntry) {
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isExpRegion() || this.notificationMediaManager.getOplusNotificationMediaManagerExt().isMediaNotification(notificationEntry) || notificationEntry.getImportance() >= 3 || NotificationUtilsKt.isWechatCallingNotification(notificationEntry)) ? false : true;
    }

    @Override // com.android.systemui.notification.OplusNotificationIconStatusBarHelper
    public boolean oplusShouldShowIcon(NotificationEntry notificationEntry) {
        if (notificationEntry.getRow().getVisibility() == 8) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("entry:", notificationEntry.getKey(), " hide for row", "OplusNotificationIconStatusBarHelperImpl-->", "SystemUi--Statusbar");
            }
            return false;
        }
        if (((NotificationCenterHelper) this.notificationCenterHelper.get()).canShowIcon(notificationEntry)) {
            return true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("entry:", notificationEntry.getKey(), " hide for notificationCenterHelper", "OplusNotificationIconStatusBarHelperImpl-->", "SystemUi--Statusbar");
        }
        return false;
    }
}
