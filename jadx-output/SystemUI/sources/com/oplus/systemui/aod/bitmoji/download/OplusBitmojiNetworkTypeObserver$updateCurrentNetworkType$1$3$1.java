package com.oplus.systemui.aod.bitmoji.download;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1$3$1 implements Runnable {
    public /* synthetic */ OplusBitmojiNetworkTypeObserver.OnNetworkTypeChangeListener $it;
    public /* synthetic */ OplusBitmojiNetworkTypeObserver this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBitmojiNetworkTypeObserver.OnNetworkTypeChangeListener onNetworkTypeChangeListener = this.$it;
        int i = this.this$0.mNetworkType;
        OplusBitmojiDownloadManager.AnonymousClass2 anonymousClass2 = (OplusBitmojiDownloadManager.AnonymousClass2) onNetworkTypeChangeListener;
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = anonymousClass2.this$0;
        boolean zIsOwnerClockBitmoji = oplusBitmojiDownloadManager.isOwnerClockBitmoji();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "OplusBitmojiDownloadManager", KeyguardLogger$$ExternalSyntheticOutline0.m("onNetworkTypeChange: networkType= ", i, ", isOwnerClockBitmoji= ", zIsOwnerClockBitmoji));
        }
        OplusBitmojiHelper.getInstance().shouldNotifyDownloadStatusChange();
        oplusBitmojiDownloadManager.showStickerUpdateNotificationIfPossible();
        OplusBitmojiHelper oplusBitmojiHelper = OplusBitmojiHelper.getInstance();
        OplusBitmojiDownloadManager$$ExternalSyntheticLambda2 oplusBitmojiDownloadManager$$ExternalSyntheticLambda2 = new OplusBitmojiDownloadManager$$ExternalSyntheticLambda2(1);
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda2.f$0 = anonymousClass2;
        oplusBitmojiDownloadManager$$ExternalSyntheticLambda2.f$1 = zIsOwnerClockBitmoji;
        VarHandle.storeStoreFence();
        oplusBitmojiHelper.getBitmojiStatusWithCb(oplusBitmojiDownloadManager$$ExternalSyntheticLambda2);
    }
}
