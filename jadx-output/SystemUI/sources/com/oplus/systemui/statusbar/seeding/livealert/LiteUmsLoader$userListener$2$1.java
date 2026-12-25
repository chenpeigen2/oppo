package com.oplus.systemui.statusbar.seeding.livealert;

import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LiteUmsLoader$userListener$2$1 implements IMultiUserListener {
    public /* synthetic */ LiteUmsLoader this$0;

    @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
    public final void onUnlocked() {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "LiteUmsLoader", "onUnlocked", null, 8);
        LiteUmsLoader liteUmsLoader = this.this$0;
        LiteUmsLoader.access$resetState(liteUmsLoader);
        liteUmsLoader.getNetworkMonitor().start();
    }
}
