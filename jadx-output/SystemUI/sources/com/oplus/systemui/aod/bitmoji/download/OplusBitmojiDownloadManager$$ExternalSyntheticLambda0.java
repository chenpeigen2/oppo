package com.oplus.systemui.aod.bitmoji.download;

import android.util.Log;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiDownloadManager$$ExternalSyntheticLambda0 implements OplusBitmojiHelper.BitmojiCallback {
    public /* synthetic */ OplusBitmojiDownloadManager f$0;
    public /* synthetic */ String f$1;

    @Override // com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.BitmojiCallback
    public final void bitmojiStatusCallback(int i) {
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = this.f$0;
        String str = this.f$1;
        if (!oplusBitmojiDownloadManager.checkAccessAvaiable(i, false)) {
            Log.d("OplusBitmojiDownloadManager", "startDownloadPackIfPossible: access unavailable");
            return;
        }
        if (oplusBitmojiDownloadManager.mBgHandler.hasMessages(3, str)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", "startDownloadPackIfPossible: already in download list");
            }
        } else {
            OplusBitmojiDownloadManager.createPackDirIfNeeded(str);
            if (oplusBitmojiDownloadManager.mDownloadInfo.isPackNeedsUpdateOrDownload(str)) {
                oplusBitmojiDownloadManager.logUpdateStickerEvent(false);
                oplusBitmojiDownloadManager.checkIfPackNeedsToDownload(str, false);
            }
        }
    }
}
