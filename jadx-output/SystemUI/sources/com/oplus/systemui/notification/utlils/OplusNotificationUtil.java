package com.oplus.systemui.notification.utlils;

import android.os.SystemClock;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.shutdown.subdisplay.ShutdownView;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusNotificationUtil {
    public static final OplusNotificationUtil INSTANCE = new OplusNotificationUtil();
    private static final Set<String> SPECIAL_HEIGHT_LANGUAGES = SetsKt__SetsJVMKt.setOf(ShutdownView.CONFIGURATION_MY);
    private static final String TAG = "OplusNotificationUtils";

    public static final boolean isSpecialHeightLanguage() {
        return SPECIAL_HEIGHT_LANGUAGES.contains(Locale.getDefault().getLanguage());
    }

    public static final void notifyClickToNms(String str) {
        NotificationClickNotifier notificationClickNotifier = (NotificationClickNotifier) DependencyEx.sDependency.getDependency(NotificationClickNotifier.class);
        NotificationVisibilityProviderImpl notificationVisibilityProviderImpl = (NotificationVisibilityProviderImpl) DependencyEx.sDependency.getDependency(NotificationVisibilityProviderImpl.class);
        if (str != null) {
            NotificationVisibility notificationVisibilityObtain = notificationVisibilityProviderImpl != null ? notificationVisibilityProviderImpl.obtain(str, true) : null;
            if (notificationVisibilityObtain != null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    KeyguardSettingProvider$$ExternalSyntheticOutline0.m("[notifyClickToNms] open float window notificationKey: ", str, "OplusNotificationUtils-->", "SystemUi--Notification");
                }
                if (notificationClickNotifier != null) {
                    notificationClickNotifier.onNotificationClick(str, notificationVisibilityObtain);
                }
            }
        }
    }

    public static final boolean shouldSuppressPeekDuringLaunch(NotificationEntry notificationEntry, NotificationEntry notificationEntry2) {
        if (notificationEntry2 != null && notificationEntry2 != notificationEntry) {
            ExpandableNotificationRow row = notificationEntry2.getRow();
            if (row == null) {
                row = null;
            }
            if (row == null || !row.mLaunchAnimationRunning) {
                return false;
            }
            OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx = row.mRowEx;
            if (SystemClock.elapsedRealtime() - (oplusExpandableNotificationRowEx != null ? oplusExpandableNotificationRowEx.getWillLaunchTimestamp() : 0L) < 300) {
                return true;
            }
        }
        return false;
    }
}
