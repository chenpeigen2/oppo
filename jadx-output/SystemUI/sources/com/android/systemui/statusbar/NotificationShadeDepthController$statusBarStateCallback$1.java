package com.android.systemui.statusbar;

import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationShadeDepthController$statusBarStateCallback$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ NotificationShadeDepthController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        notificationShadeDepthController.prevDozeAmount = f2;
        NotificationShadeDepthController.access$updateWakeBlurRadius(notificationShadeDepthController, f2);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        if (z) {
            notificationShadeDepthController.getShadeAnimation().finishIfRunning();
            notificationShadeDepthController.getBrightnessMirrorSpring().finishIfRunning();
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        Integer existingStatusBarState = notificationShadeDepthController.getExistingStatusBarState();
        if (existingStatusBarState != null && existingStatusBarState.intValue() == 1 && i == 0 && ((Boolean) notificationShadeDepthController.keyguardInteractor.isDreaming().getValue()).booleanValue()) {
            return;
        }
        notificationShadeDepthController.setExistingStatusBarState(Integer.valueOf(i));
        float shadeExpansion = notificationShadeDepthController.getShadeExpansion();
        boolean z = notificationShadeDepthController.prevTracking;
        notificationShadeDepthController.updateShadeAnimationBlur(notificationShadeDepthController.prevShadeDirection, shadeExpansion, notificationShadeDepthController.prevShadeVelocity, z);
        notificationShadeDepthController.scheduleUpdate();
    }
}
