package com.oplus.systemui.notification.row.menupanel.session;

import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPrepareAll implements OverlayMenuPrepare {
    private OverlayMenuPrepareCallback callback;
    public boolean cancelled;
    public boolean failed;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    public int remaining;
    private final List<OverlayMenuPrepare> steps;

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayMenuPrepareAll(List<? extends OverlayMenuPrepare> list) {
        this.steps = list;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
        Iterator<T> it = this.steps.iterator();
        while (it.hasNext()) {
            ((OverlayMenuPrepare) it.next()).cancel();
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        this.callback = overlayMenuPrepareCallback;
        this.cancelled = false;
        this.failed = false;
        if (this.steps.isEmpty()) {
            overlayMenuPrepareCallback.onReady();
            return;
        }
        this.remaining = this.steps.size();
        for (OverlayMenuPrepare overlayMenuPrepare : this.steps) {
            OverlayMenuPrepareAll$start$1$1 overlayMenuPrepareAll$start$1$1 = new OverlayMenuPrepareAll$start$1$1();
            overlayMenuPrepareAll$start$1$1.this$0 = this;
            overlayMenuPrepareAll$start$1$1.$callback = overlayMenuPrepareCallback;
            VarHandle.storeStoreFence();
            overlayMenuPrepare.start(overlayMenuPrepareAll$start$1$1);
        }
    }
}
