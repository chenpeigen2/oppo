package com.oplus.systemui.qs.external;

import android.os.IBinder;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class InnerCustomTileConnection$deathRecipient$1 implements IBinder.DeathRecipient {
    public /* synthetic */ InnerCustomTileConnection this$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        String str = this.this$0.logTag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->binderDied", "SystemUi--QuickSettings");
        }
        this.this$0.handleDeath();
    }
}
