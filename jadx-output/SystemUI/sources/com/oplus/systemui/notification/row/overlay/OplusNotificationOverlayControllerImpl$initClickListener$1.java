package com.oplus.systemui.notification.row.overlay;

import android.view.View;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationOverlayControllerImpl$initClickListener$1 implements View.OnClickListener {
    public /* synthetic */ NotificationOverlayBackgroundView $view;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.$view.isVisibleToUser()) {
            ILockScreenExtStateController iLockScreenExtStateController = (ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class);
            ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
            int newState = ((ILockScreenExtStateController.ExtStateEvent) iLockScreenExtStateController.getExtStateEvent().getValue()).getNewState();
            companion.getClass();
            if (newState == 3) {
                iLockScreenExtStateController.goToExtState(true, 0, "ExpandClicked:sinking_to_stack", 125, null);
            } else {
                ILockScreenExtStateController.tryGotoShadeLockState$default(iLockScreenExtStateController, "ClickNotificationOverlay", 0.0f, null, 28);
            }
        }
    }
}
