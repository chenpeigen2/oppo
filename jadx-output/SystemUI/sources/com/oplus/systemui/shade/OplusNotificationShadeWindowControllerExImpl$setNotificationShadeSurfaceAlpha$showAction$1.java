package com.oplus.systemui.shade;

import android.view.SurfaceControl;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationShadeWindowControllerExImpl$setNotificationShadeSurfaceAlpha$showAction$1 implements Runnable {
    public /* synthetic */ float $alpha;
    public /* synthetic */ OplusNotificationShadeWindowControllerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ViewRootImpl viewRootImpl;
        SurfaceControl surfaceControl;
        ViewGroup windowRootView = ((NotificationShadeWindowController) this.this$0.notificationShadeWindowController.get()).getWindowRootView();
        if (windowRootView == null || (viewRootImpl = windowRootView.getViewRootImpl()) == null || (surfaceControl = viewRootImpl.getSurfaceControl()) == null) {
            return;
        }
        float f = this.$alpha;
        if (surfaceControl.isValid()) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, OplusNotificationShadeWindowControllerExImpl.TAG, "NotificationShade SurfaceControl setAlpha=" + f, null, 8);
                transaction.setAlpha(surfaceControl, f);
                transaction.apply();
                CloseableKt.closeFinally(transaction, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(transaction, th);
                    throw th2;
                }
            }
        }
    }
}
