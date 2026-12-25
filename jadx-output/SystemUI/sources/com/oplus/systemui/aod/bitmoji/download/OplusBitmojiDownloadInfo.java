package com.oplus.systemui.aod.bitmoji.download;

import android.content.Context;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.download.item.Avatar;
import com.oplus.systemui.aod.bitmoji.download.item.Pack;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusBitmojiDownloadInfo {
    public final Avatar mAvatar;
    public final Context mContext;
    public final HashMap mPackMap = new HashMap();

    public OplusBitmojiDownloadInfo(Context context) {
        this.mContext = context;
        Avatar avatar = new Avatar();
        avatar.mNeedsUpdate = true;
        this.mAvatar = avatar;
    }

    public Avatar getAvatar() {
        return this.mAvatar;
    }

    public final boolean isAvatarNeedsUpdate() {
        return !OplusBitmojiHelper.getInstance().getAvatarFile().exists() || this.mAvatar.mNeedsUpdate;
    }

    public final boolean isPackNeedsUpdateOrDownload(String str) {
        Pack pack = (Pack) this.mPackMap.get(str);
        if (pack != null) {
            return pack.needsDownload() || pack.mNeedsUpdate;
        }
        return false;
    }
}
