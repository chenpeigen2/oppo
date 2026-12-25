package com.oplus.systemui.qs.tiles;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BreathingLightTile$breathFlashCloseRunable$1 implements Runnable {
    public /* synthetic */ BreathingLightTile this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_QS, this.this$0.TAG, "breathFlashCloseRunable", null, 8);
        this.this$0.setBreathLightFlash(false);
    }
}
