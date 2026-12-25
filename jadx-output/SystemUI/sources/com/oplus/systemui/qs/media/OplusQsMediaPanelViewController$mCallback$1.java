package com.oplus.systemui.qs.media;

import android.os.Handler;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.qs.media.OplusQsMediaPanelViewController;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsMediaPanelViewController$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusQsMediaPanelViewController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "onUserSwitchComplete userId is " + i);
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = this.this$0;
        ((OplusQsBaseMediaPanelView) oplusQsMediaPanelViewController.mView).setMediaOutputView();
        Handler handler = oplusQsMediaPanelViewController.bgHandler;
        OplusQsMediaPanelViewController.RunnableC22111 runnableC22111 = new OplusQsMediaPanelViewController.RunnableC22111(4);
        runnableC22111.this$0 = oplusQsMediaPanelViewController;
        VarHandle.storeStoreFence();
        handler.post(runnableC22111);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        OplusNotificationLogger.logMediaPanel("OplusQsMediaPanelViewController", "onUserSwitching userId is " + i);
        OplusQsMediaPanelViewController oplusQsMediaPanelViewController = this.this$0;
        OplusQsMediaPanelViewController.RunnableC22111 runnableC22111 = new OplusQsMediaPanelViewController.RunnableC22111(6);
        runnableC22111.this$0 = oplusQsMediaPanelViewController;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(runnableC22111);
    }
}
