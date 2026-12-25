package com.android.systemui.util.concurrency;

import android.os.Looper;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ExecutionImpl implements Execution {
    public final Looper mainLooper = Looper.getMainLooper();

    public final void assertIsMainThread() {
        if (this.mainLooper.isCurrentThread()) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(CursorUtil$$ExternalSyntheticOutline0.m("should be called from the main thread. Main thread name=", this.mainLooper.getThread().getName(), " Thread.currentThread()=", Thread.currentThread().getName()));
    }
}
