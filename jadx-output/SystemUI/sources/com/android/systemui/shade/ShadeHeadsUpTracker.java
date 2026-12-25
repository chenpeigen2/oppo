package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeHeadsUpTracker {
    void addTrackingHeadsUpListener(BiConsumer<ExpandableNotificationRow, String> biConsumer);

    ExpandableNotificationRow getTrackedHeadsUpNotification();

    void removeTrackingHeadsUpListener(BiConsumer<ExpandableNotificationRow, String> biConsumer);

    void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController);
}
