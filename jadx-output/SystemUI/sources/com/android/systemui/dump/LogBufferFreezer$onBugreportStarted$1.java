package com.android.systemui.dump;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LogBufferFreezer$onBugreportStarted$1 implements Runnable {
    public /* synthetic */ LogBufferFreezer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Log.i("LogBufferFreezer", "Unfreezing log buffers");
        this.this$0.pendingToken = null;
        ((DumpManagerImpl) this.this$0.dumpManager).unfreezeBuffers();
    }
}
