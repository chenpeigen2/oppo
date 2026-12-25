package com.android.systemui.media.taptotransfer;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttCommandLineHelper$SenderCommand$execute$1 implements Runnable {
    public /* synthetic */ Integer $displayState;

    @Override // java.lang.Runnable
    public final void run() {
        Log.i("MediaTransferCli", "Undo triggered for " + this.$displayState);
    }
}
