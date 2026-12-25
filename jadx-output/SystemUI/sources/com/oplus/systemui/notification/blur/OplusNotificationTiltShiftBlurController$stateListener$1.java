package com.oplus.systemui.notification.blur;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutControllerExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationTiltShiftBlurController$stateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusNotificationTiltShiftBlurController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        OplusNotificationTiltShiftBlurController oplusNotificationTiltShiftBlurController = this.this$0;
        oplusNotificationTiltShiftBlurController.currentStatusBarState = i;
        OplusNotificationTiltShiftBlurController.access$applyCurrentState(oplusNotificationTiltShiftBlurController, "onStateChanged");
        ((NotificationStackScrollLayoutControllerExt) oplusNotificationTiltShiftBlurController.notificationStackScrollLayoutControllerExt.get()).onStatusBarStateChanged(i);
    }
}
