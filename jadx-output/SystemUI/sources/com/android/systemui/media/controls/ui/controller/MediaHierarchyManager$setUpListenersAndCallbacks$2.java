package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.notification.stackednotification.StackedNotificationEx;
import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$2 implements StatusBarStateController.StateListener {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        this.this$0.setDozeAnimationRunning((f == 0.0f || f == 1.0f) ? false : true);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (z) {
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
            mediaHierarchyManager.setQsExpanded(false);
            mediaHierarchyManager.closeGuts();
        } else {
            mediaHierarchyManager.setDozeAnimationRunning(false);
        }
        mediaHierarchyManager.updateUserVisibility();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onExpandedChanged(boolean z) {
        this.this$0.updateUserVisibility();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        mediaHierarchyManager.updateTargetState();
        mediaHierarchyManager.updateUserVisibility();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStatePreChange(int i, int i2) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (i2 == 2 && i == 1 && mediaHierarchyManager.fullShadeTransitionProgress < 1.0f && !((StackedNotificationEx) DependencyEx.sDependency.getDependency(StackedNotificationEx.class)).isStackedNotification$1()) {
            mediaHierarchyManager.setTransitionToFullShadeAmount(mediaHierarchyManager.distanceForFullShadeTransition);
        }
        mediaHierarchyManager.statusbarState = i2;
        MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, false, 3);
        if (i2 == i || i2 != 1) {
            return;
        }
        for (MediaHost mediaHost : mediaHierarchyManager.mediaHosts) {
            if (mediaHost != null) {
                mediaHost.updateViewVisibility();
            }
        }
    }
}
