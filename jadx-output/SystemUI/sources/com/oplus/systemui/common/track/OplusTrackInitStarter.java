package com.oplus.systemui.common.track;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusTrackInitStarter implements CoreStartable {
    private final Context context;

    public OplusTrackInitStarter(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        OplusTrackProxyUtil.init(this.context);
    }
}
