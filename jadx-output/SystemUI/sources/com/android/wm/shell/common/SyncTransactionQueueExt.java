package com.android.wm.shell.common;

import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class SyncTransactionQueueExt {
    private final ArrayList<Runnable> mIdleHandlers = new ArrayList<>();

    public void addIdleHandlerLocked(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        this.mIdleHandlers.add(runnable);
    }

    @ShellMainThread
    public void onQueueIdleLocked() {
        int size = this.mIdleHandlers.size();
        if (size <= 0) {
            return;
        }
        Runnable[] runnableArr = (Runnable[]) this.mIdleHandlers.toArray(new Runnable[size]);
        for (int i = 0; i < size; i++) {
            Runnable runnable = runnableArr[i];
            try {
                runnable.run();
            } catch (Throwable unused) {
            }
            this.mIdleHandlers.remove(runnable);
        }
    }

    public void removeIdleHandlerLocked(Runnable runnable) {
        this.mIdleHandlers.remove(runnable);
    }
}
