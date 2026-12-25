package com.android.systemui.qs.external;

import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class TileServiceManager$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ TileServiceManager f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TileServiceManager tileServiceManager = this.f$0;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "TileServiceManager", "OnServiceConnected clearPendingBind " + tileServiceManager.mStateManager.getComponent());
        }
        tileServiceManager.mPendingBind = false;
    }
}
