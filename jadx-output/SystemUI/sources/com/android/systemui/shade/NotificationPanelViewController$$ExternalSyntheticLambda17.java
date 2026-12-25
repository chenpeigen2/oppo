package com.android.systemui.shade;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.shared.system.QuickStepContract;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda17 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        boolean z = NotificationPanelViewController.DEBUG_LOGCAT;
        notificationPanelViewController.mIsGestureNavigation = QuickStepContract.isGesturalMode(i);
    }
}
