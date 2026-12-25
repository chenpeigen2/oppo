package com.oplus.systemui.aod.bitmoji;

import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadInfo;
import com.oplus.systemui.aod.bitmoji.download.OplusBitmojiDownloadManager;
import com.oplus.systemui.aod.bitmoji.download.item.Avatar;
import com.oplus.systemui.aod.bitmoji.download.item.Pack;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiHelper$$ExternalSyntheticLambda0 implements OplusBitmojiHelper.BitmojiCallback {
    public /* synthetic */ OplusBitmojiHelper f$0;

    @Override // com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper.BitmojiCallback
    public final void bitmojiStatusCallback(int i) {
        OplusBitmojiHelper oplusBitmojiHelper = this.f$0;
        OplusBitmojiDownloadManager oplusBitmojiDownloadManager = oplusBitmojiHelper.mDownloadManager;
        boolean zIsClockBitmoji = OplusBitmojiHelper.isClockBitmoji(oplusBitmojiHelper.mContext);
        boolean zIsApplyFirstTime = OplusBitmojiHelper.getInstance().isApplyFirstTime();
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, "OplusBitmojiHelper", KeyguardLogger$$ExternalSyntheticOutline0.m("updateUserStickers: status= ", i, ", isClockBitmoji= ", ", isApplyFirstTime= ", zIsClockBitmoji), zIsApplyFirstTime);
        }
        MdmLogger.getInstance(oplusBitmojiDownloadManager.mContext).doCounterAndSave(MdmLogger.MDM_UPDATE, null);
        OplusBitmojiDownloadInfo oplusBitmojiDownloadInfo = oplusBitmojiDownloadManager.mDownloadInfo;
        Avatar avatar = oplusBitmojiDownloadInfo.mAvatar;
        avatar.setNeedsUpdate(true);
        avatar.writeToFile(oplusBitmojiDownloadInfo.mContext);
        if (!zIsApplyFirstTime) {
            for (Pack pack : oplusBitmojiDownloadInfo.mPackMap.values()) {
                pack.setNeedsUpdate(true);
                try {
                    pack.writeToFile(oplusBitmojiDownloadInfo.mContext);
                } catch (Exception e) {
                    Log.e("OplusBitmojiDownloadInfo", "needsUpdate pack write to file error" + pack.getPackId(), e);
                }
            }
        }
        if (!zIsClockBitmoji) {
            if (i == 1) {
                oplusBitmojiDownloadManager.startDownloadAvatar(false);
            }
            oplusBitmojiHelper.getNotificationManager().checkNeedToShowReadyNotification();
        } else if (i == 1) {
            oplusBitmojiDownloadManager.startDownloadAll(false, true);
        }
        if (!oplusBitmojiHelper.mContext.getSharedPreferences("bitmoji_info_prefs", 0).getBoolean("avatar_set", false) && i == 1) {
            oplusBitmojiHelper.avatarSet(true);
        }
        oplusBitmojiDownloadManager.showStickerUpdateNotificationIfPossible();
        oplusBitmojiHelper.shouldNotifyDownloadStatusChange();
    }
}
