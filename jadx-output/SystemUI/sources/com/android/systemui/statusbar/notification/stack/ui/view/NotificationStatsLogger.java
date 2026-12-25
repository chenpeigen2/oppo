package com.android.systemui.statusbar.notification.stack.ui.view;

import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationStatsLogger extends NotificationRowStatsLogger {
    void onLockscreenOrShadeInteractive(boolean z, List<ActiveNotificationModel> list);

    void onLockscreenOrShadeNotInteractive(List<ActiveNotificationModel> list);

    @Override // com.android.systemui.statusbar.notification.stack.ui.view.NotificationRowStatsLogger
    void onNotificationExpansionChanged(String str, boolean z, int i, boolean z2);

    void onNotificationLocationsChanged(Callable<Map<String, Integer>> callable, Map<String, Integer> map);

    void onNotificationRemoved(String str);

    void onNotificationUpdated(String str);
}
