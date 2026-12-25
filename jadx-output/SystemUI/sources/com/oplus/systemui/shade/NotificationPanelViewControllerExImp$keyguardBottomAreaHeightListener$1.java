package com.oplus.systemui.shade;

import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPanelViewControllerExImp$keyguardBottomAreaHeightListener$1 implements OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener {
    public /* synthetic */ NotificationPanelViewControllerExImp this$0;

    @Override // com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx.BottomAreaHeightListener
    public final void onKeyguardBottomAreaHeightChange() {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelViewControllerExImp", "onKeyguardBottomAreaHeightChange", null, 8);
        ThreadManager companion = ThreadManager.Companion.getInstance();
        NotificationPanelViewControllerExImp notificationPanelViewControllerExImp = this.this$0;
        NotificationPanelViewControllerExImp$onTrackingStarted$2$1 notificationPanelViewControllerExImp$onTrackingStarted$2$1 = new NotificationPanelViewControllerExImp$onTrackingStarted$2$1(2);
        notificationPanelViewControllerExImp$onTrackingStarted$2$1.$this_run = notificationPanelViewControllerExImp;
        VarHandle.storeStoreFence();
        companion.postInMainThread(notificationPanelViewControllerExImp$onTrackingStarted$2$1);
    }
}
