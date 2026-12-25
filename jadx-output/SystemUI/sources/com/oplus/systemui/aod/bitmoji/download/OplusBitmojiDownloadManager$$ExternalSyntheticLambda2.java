package com.oplus.systemui.aod.bitmoji.download;

import android.util.Log;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiDownloadManager$$ExternalSyntheticLambda2 implements OplusBitmojiHelper.BitmojiCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;

    @Override // com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.BitmojiCallback
    public final void bitmojiStatusCallback(int i) {
        switch (this.$r8$classId) {
            case 0:
                OplusBitmojiDownloadManager oplusBitmojiDownloadManager = (OplusBitmojiDownloadManager) this.f$0;
                boolean z = this.f$1;
                OplusBitmojiDownloadManager.H h = oplusBitmojiDownloadManager.mBgHandler;
                if (!oplusBitmojiDownloadManager.checkAccessAvaiable(i, true)) {
                    Log.d("OplusBitmojiDownloadManager", "startDownloadAvatar: access unavailable");
                    break;
                } else {
                    oplusBitmojiDownloadManager.wakeLockAcquire();
                    h.removeMessages(2);
                    h.sendMessage(h.obtainMessage(2, z ? 1 : 0, 0));
                    break;
                }
            default:
                OplusBitmojiDownloadManager.AnonymousClass2 anonymousClass2 = (OplusBitmojiDownloadManager.AnonymousClass2) this.f$0;
                boolean z2 = this.f$1;
                OplusBitmojiDownloadManager oplusBitmojiDownloadManager2 = anonymousClass2.this$0;
                if (!oplusBitmojiDownloadManager2.checkAccessAvaiable(i, false)) {
                    Log.d("OplusBitmojiDownloadManager", "onNetworkTypeChange: access unavailable");
                    oplusBitmojiDownloadManager2.stopAllTask();
                    break;
                } else if (z2) {
                    oplusBitmojiDownloadManager2.startDownloadAll("recover detect by network", false);
                    break;
                }
                break;
        }
    }
}
