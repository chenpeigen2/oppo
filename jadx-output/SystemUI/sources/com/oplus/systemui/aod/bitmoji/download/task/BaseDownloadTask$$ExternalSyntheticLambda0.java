package com.oplus.systemui.aod.bitmoji.download.task;

import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BaseDownloadTask$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BaseDownloadTask f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BaseDownloadTask baseDownloadTask = this.f$0;
        boolean z = this.f$1;
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = baseDownloadTask.mListener;
        if (z) {
            oplusBitmojiDownloadManager.onDownloadSuccess(baseDownloadTask.key());
        } else {
            oplusBitmojiDownloadManager.onDownloadFail(baseDownloadTask.key());
        }
    }
}
