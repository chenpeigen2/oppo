package com.android.systemui.shade;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeHeadsUpTrackerEmptyImpl implements ShadeHeadsUpTracker {
    private final ExpandableNotificationRow trackedHeadsUpNotification;

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public void addTrackingHeadsUpListener(BiConsumer<ExpandableNotificationRow, String> biConsumer) {
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public ExpandableNotificationRow getTrackedHeadsUpNotification() {
        return this.trackedHeadsUpNotification;
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public void removeTrackingHeadsUpListener(BiConsumer<ExpandableNotificationRow, String> biConsumer) {
    }

    @Override // com.android.systemui.shade.ShadeHeadsUpTracker
    public void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
    }
}
