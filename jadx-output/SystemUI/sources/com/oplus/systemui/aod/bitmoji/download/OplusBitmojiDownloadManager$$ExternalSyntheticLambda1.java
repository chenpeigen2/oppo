package com.oplus.systemui.aod.bitmoji.download;

import android.util.Log;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiDownloadManager$$ExternalSyntheticLambda1 implements OplusBitmojiHelper.BitmojiCallback {
    public /* synthetic */ OplusBitmojiDownloadManager f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.BitmojiCallback
    public final void bitmojiStatusCallback(int i) {
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        OplusBitmojiDownloadManager.H h = oplusBitmojiDownloadManager.mBgHandler;
        if (!oplusBitmojiDownloadManager.checkAccessAvaiable(i, z)) {
            Log.d("OplusBitmojiDownloadManager", "startDownloadAll: access unavailable");
            return;
        }
        oplusBitmojiDownloadManager.stopAllTask();
        oplusBitmojiDownloadManager.wakeLockAcquire();
        h.sendMessageDelayed(h.obtainMessage(1, z ? 1 : 0, 0), z2 ? 1000L : 0L);
    }
}
