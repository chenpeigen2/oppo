package com.android.systemui.shade;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.shared.system.QuickStepContract;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationsQSContainerController$onInit$currentMode$1 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ NotificationsQSContainerController this$0;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.this$0.isGestureNavigation = QuickStepContract.isGesturalMode(i);
    }
}
