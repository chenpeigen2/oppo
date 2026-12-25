package com.android.systemui.shade.display;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PendingDisplayChangeController$toSingleShot$1 implements Runnable {
    public /* synthetic */ Runnable $this_toSingleShot;
    public AtomicBoolean executed;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.executed.compareAndSet(false, true)) {
            this.$this_toSingleShot.run();
        }
    }
}
