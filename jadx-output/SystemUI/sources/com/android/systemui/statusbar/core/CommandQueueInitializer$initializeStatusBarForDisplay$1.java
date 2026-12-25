package com.android.systemui.statusbar.core;

import android.os.Binder;
import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommandQueueInitializer$initializeStatusBarForDisplay$1 implements Runnable {
    public /* synthetic */ int $disabledFlags1;
    public /* synthetic */ int $disabledFlags2;
    public /* synthetic */ int $displayId;
    public /* synthetic */ CommandQueueInitializer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.commandQueue.disable(this.$displayId, this.$disabledFlags1, this.$disabledFlags2, false);
        try {
            Binder binder = new Binder();
            this.this$0.barService.disable(2097152, binder, this.this$0.context.getPackageName());
            this.this$0.barService.disable(0, binder, this.this$0.context.getPackageName());
        } catch (RemoteException e) {
            e.rethrowFromSystemServer().getClass();
        }
    }
}
