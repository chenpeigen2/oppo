package com.oplus.keyguard.covermanager;

import android.view.View;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCoverWindowManagerImpl$attachStatelistener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OplusCoverWindowManagerImpl this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        OplusNotificationLogger.logCoverMediaPanel("OplusCoverWindowManagerImpl", "Cover onViewAttachedToWindow notify");
        this.this$0.mKeyguardUpdateMonitor.notifyCoverViewAttachedStateChange(1);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        OplusNotificationLogger.logCoverMediaPanel("OplusCoverWindowManagerImpl", "Cover onViewDetachedFromWindow notify");
        this.this$0.mKeyguardUpdateMonitor.notifyCoverViewAttachedStateChange(0);
    }
}
