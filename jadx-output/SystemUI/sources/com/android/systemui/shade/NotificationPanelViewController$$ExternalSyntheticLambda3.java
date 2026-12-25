package com.android.systemui.shade;

import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda3 implements QuickSettingsControllerImpl.ExpansionHeightListener, QuickSettingsControllerImpl.ApplyClippingImmediatelyListener, QuickSettingsControllerImpl.FlingQsWithoutClickListener, QuickSettingsControllerImpl.ExpansionHeightSetToMaxListener, NotificationStackScrollLayout.OnEmptySpaceClickListener, NotificationPanelView.RtlChangeListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    public void onExpansionHeightSetToMax(boolean z) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        boolean z2 = NotificationPanelViewController.DEBUG_LOGCAT;
        if (z) {
            notificationPanelViewController.requestScrollerTopPaddingUpdate();
        }
        notificationPanelViewController.updateExpandedHeightToMaxHeight();
    }
}
