package com.oplus.systemui.aod.bitmoji.download.task;

import com.oplus.systemui.aod.bitmoji.OplusBitmojiAodProvider;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.item.Avatar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AvatarDownloadTask extends BaseDownloadTask {
    public Avatar mAvatar;

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        boolean zSaveImageToFile;
        Boolean boolValueOf;
        Avatar avatar = this.mAvatar;
        boolean z = false;
        try {
            zSaveImageToFile = saveImageToFile(getBitmojiHelper().getSelfieUri(), getBitmojiHelper().getAvatarFile());
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (Thread.currentThread().isInterrupted()) {
                boolValueOf = Boolean.FALSE;
            } else {
                if (zSaveImageToFile) {
                    avatar.setNeedsUpdate(false);
                    avatar.writeToFile(this.mContext);
                    OplusBitmojiHelper.getInstance().migrateAvatarPreview();
                    OplusBitmojiAodProvider.notifyAvatarUpdate(this.mContext);
                }
                boolValueOf = Boolean.valueOf(zSaveImageToFile);
            }
            onTaskDone();
            onDownloadDone(zSaveImageToFile);
            return boolValueOf;
        } catch (Throwable th2) {
            th = th2;
            z = zSaveImageToFile;
            onTaskDone();
            onDownloadDone(z);
            throw th;
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.download.task.BaseDownloadTask
    public final String key() {
        return Avatar.KEY_AVATAR;
    }
}
