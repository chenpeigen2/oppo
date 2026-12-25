package com.oplus.systemui.notification.row.menupanel.session;

import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPrepareAll$start$1$1$onFailed$1 implements Runnable {
    public /* synthetic */ OverlayMenuPrepareCallback $callback;
    public /* synthetic */ String $reason;
    public /* synthetic */ OverlayMenuPrepareAll this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OverlayMenuPrepareAll overlayMenuPrepareAll = this.this$0;
        if (overlayMenuPrepareAll.cancelled || overlayMenuPrepareAll.failed) {
            return;
        }
        overlayMenuPrepareAll.failed = true;
        Iterator it = overlayMenuPrepareAll.steps.iterator();
        while (it.hasNext()) {
            ((OverlayMenuPrepare) it.next()).cancel();
        }
        this.$callback.onFailed(this.$reason);
    }
}
