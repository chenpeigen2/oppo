package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MagneticNotificationRowManager$Companion$Empty$1 implements MagneticNotificationRowManager {
    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final int getDetachDirection(ExpandableNotificationRow expandableNotificationRow) {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final boolean isMagneticRowSwipedDismissible(ExpandableNotificationRow expandableNotificationRow, float f) {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void onDensityChange(float f) {
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void onMagneticInteractionEnd(ExpandableNotificationRow expandableNotificationRow, boolean z, Float f) {
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void reset() {
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void resetRoundness() {
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public void setInfoProvider(MagneticNotificationRowManager.SwipeInfoProvider swipeInfoProvider) {
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final void setMagneticAndRoundableTargets(ExpandableNotificationRow expandableNotificationRow, NotificationStackScrollLayout notificationStackScrollLayout, NotificationSectionsManager notificationSectionsManager) {
    }

    @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager
    public final boolean setMagneticRowTranslation(ExpandableNotificationRow expandableNotificationRow, float f) {
        return false;
    }
}
