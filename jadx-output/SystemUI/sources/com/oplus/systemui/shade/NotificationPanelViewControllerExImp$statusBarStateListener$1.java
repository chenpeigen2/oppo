package com.oplus.systemui.shade;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationsQSContainerController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationPanelViewControllerExImp$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ NotificationPanelViewControllerExImp this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelViewControllerExImp", TextFieldBuffer$$ExternalSyntheticOutline0.m(notificationPanelViewControllerExImp.currentBarState, i, "onStateChanged, oldState: ", " -> newState: "), null, 8);
        notificationPanelViewControllerExImp.currentBarState = i;
        ((NotificationsQSContainerController) notificationPanelViewControllerExImp.notificationsQSContainerController.get()).updateBottomSpacing$1();
    }
}
