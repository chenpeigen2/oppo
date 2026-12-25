package com.android.systemui.statusbar.notification.collection.inflation;

import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotifUiAdjustmentProvider$onSensitiveStateChangedListener$1 implements Runnable {
    public /* synthetic */ NotifUiAdjustmentProvider this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<E> it = this.this$0.dirtyListeners.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
